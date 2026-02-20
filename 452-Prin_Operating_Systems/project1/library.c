/*
* File: library.c
* Author: Arsha Wissinger
* Purpose: Creating small graphics library that can set a pixel to a particular
* color, draw some basic shapes, and read keypresses.
*/

#include <fcntl.h>
#include <unistd.h>
#include <stdint.h>
#include <stddef.h>
#include <termios.h>
#include <sys/mman.h>
#include <sys/ioctl.h>
#include <linux/fb.h>
#include <sys/select.h>
#include <sys/time.h>
#include <time.h>
#include <sys/syscall.h>
#include "iso_font.h"

typedef uint16_t color_t;

struct termios startTermios;
color_t *frameBuffer;

/*
* getMapLength() -- returns the map length (yRes * line_length)
*/
size_t getMapLength(){
    int file = open("/dev/fb0", O_RDWR);
    if (file<0){
        _exit(1);
    }
    struct fb_var_screeninfo vScreen;
    struct fb_fix_screeninfo fScreen;
    if (ioctl(file, FBIOGET_VSCREENINFO, &vScreen)<0){
        _exit(1);
    }
    if (ioctl(file, FBIOGET_FSCREENINFO, &fScreen)<0){
        _exit(1);
    }
    close(file);
    return (size_t)vScreen.yres_virtual*(size_t)fScreen.line_length;
}

/*
* init_graphics() -- does all the work nessecary to initialize graphics library
*/
void init_graphics(){
    struct fb_var_screeninfo vScreen;
    struct fb_fix_screeninfo fScreen;
    size_t fbSize;
    int fbDesc;
    fbDesc = open("/dev/fb0", O_RDWR);
    if (fbDesc<0){
        _exit(1);
    }
    if (ioctl(fbDesc, FBIOGET_VSCREENINFO, &vScreen)<0){
        _exit(1);
    }
    if (ioctl(fbDesc, FBIOGET_FSCREENINFO, &fScreen)<0){
        _exit(1);
    }
    fbSize = (size_t)vScreen.yres_virtual*(size_t)fScreen.line_length;
    int prot = 0;
    prot |= PROT_READ;
    prot |= PROT_WRITE;
    frameBuffer = mmap(0, fbSize, prot, MAP_SHARED, fbDesc, 0);
    if (frameBuffer==MAP_FAILED){
        _exit(1);
    }
    close(fbDesc);
    if (ioctl(0, TCGETS, &startTermios)<0){
        _exit(1);
    }
    struct termios curTermios = startTermios;
    curTermios.c_lflag &= ~ICANON;
    curTermios.c_lflag &= ~ECHO;
    if (ioctl(0, TCSETS, &curTermios)<0){
        _exit(1);
    }
}

/*
* exit_graphics() -- undo whatever it is that needs to be cleaned up before the
* program exits
*/
  
void exit_graphics(){
    if (ioctl(STDIN_FILENO, TCSETS, &startTermios)<0){
        ioctl(0, TCSETS, &startTermios);
    }
    if (frameBuffer!=NULL){
        size_t map_len = getMapLength();
        if (map_len){
            munmap(frameBuffer, map_len);
        }
        frameBuffer = NULL;
    }
}

/*
* clear_screen() -- clears the frame buffer
*/
void clear_screen(){
    write(STDOUT_FILENO, "\033[2J", 4);
    write(STDOUT_FILENO, "\033[H", 3);
}

/*
* getkey() -- gets and reads user keypress 
*/
char getkey(){
    fd_set readDesc;
    FD_ZERO(&readDesc);
    FD_SET(STDIN_FILENO, &readDesc);
    struct timeval timeval;
    timeval.tv_sec = 0;
    timeval.tv_usec = 0;
    int selectVal = select(STDIN_FILENO + 1, &readDesc, NULL, NULL, &timeval);
    if (selectVal>0){
        char key;
        ssize_t readVal = read(STDIN_FILENO, &key, 1);
        if (readVal==1){
            return key;
        }
    } else if (selectVal==0){
        return '\0';
    } else {
        _exit(1);
    }
    return '\0';
}

/*
* sleep_ms(ms) -- sleeps program between frames of graphics being drawn
*/
void sleep_ms(long ms){
    if (ms<0){
        return;
    }
    struct timespec timespec;
    timespec.tv_sec = ms/1000;
    timespec.tv_nsec = ms%1000;
    timespec.tv_nsec *= 1000000;
    nanosleep(&timespec, NULL);
}

/*
* draw_pixel(x, y, color) -- takes x and y coord and a color to draw a pixel at the
* given coordinates with the given color
*/
void draw_pixel(int x, int y, color_t color){
    if (frameBuffer==NULL){
        _exit(1);
    }
    int xRes = 640;
    int yRes = 480;
    if (x<0 || y<0 || x>=xRes || y>=yRes){
        return; //maybe account for wraparound??? maybe modulo?
    }
    color_t *pointer = (color_t *)frameBuffer;
    pointer += (640*y)+x;
    *pointer = color;
}

/*
* draw_rect(x1, y1, width, height, c) -- makes a rectangle with corners (x1, y1),
* (x1+width, y1), (x1+width, y1+height), (x1, y1+height)
*/
void draw_rect(int x1, int y1, int width, int height, color_t c){
    if (frameBuffer==NULL){
        _exit(1);
    }
    if (width<=0 || height<=0){
        return;
    }
    int xRes = 640;
    int yRes = 480;
    int x2 = x1+width-1;
    int y2 = y1+height-1;
    if (x2<0 || y2<0 || x1>=xRes || y1>=yRes){
        return; //maybe account for wraparound??? maybe modulo?
    }
    if (x1 < 0){
        x1 = 0;
    }
    if (y1 < 0){
        y1 = 0;
    }
    if (x2 >= xRes){
        x2 = xRes-1;
    }
    if (y2 >= yRes){
        y2 = yRes-1;
    }
    int y = y1;
    while (y<=y2){
        color_t *row = frameBuffer+(640*y);
        int x = x1;
        while (x<=x2){
            row[x]=c;
            x++;
        }
        y++;
    }
}

/*
* draw_text(x, y, *text, color) -- draw the string with the specified color at the starting location (x,y)
*/
void draw_text(int x, int y, const char *text, color_t color) {
    if (frameBuffer==NULL){
        _exit(1);
    }
    if (text==NULL){
        return;
    }
    int curX = x;
    while (*text!='\0'){
        int curChar = (unsigned char)*text;
        int base = curChar*16;
        int row = 0;
        while (row<16){
            int bits = iso_font[base+row];
            int col = 0;
            while (col<8){
                if (bits & (0x80>>col)){
                    draw_pixel(curX+col, y+row, color);
                }
                col++;
            }
            row++;
        }
        curX+=8;
        text++;
    }
}
