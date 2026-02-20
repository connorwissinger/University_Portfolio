/*
* File: driver.c
* Author: Arsha Wissinger
* Purpose: Use the library.c functions to create an image of text showing
* "HELLO", to demonstrate library.c functionality.
*/

#include <stdint.h>
#include <stddef.h>
#include <stdio.h>

typedef uint16_t color_t;

int getXRes(void);
int getYRes(void);
int getBitsPerPixel(void);
int getLineLength(void);
size_t getMapLength(void);
void init_graphics(void);
void exit_graphics(void);
void clear_screen(void);
char getkey(void);
void sleep_ms(long ms);
void draw_pixel(int x, int y, color_t color);
void draw_rect(int x1, int y1, int width, int height, color_t c);
void draw_text(int x, int y, const char *text, color_t color);

int main(){
    init_graphics();
    clear_screen();
    draw_text((640-(5*8))/2, (480-16)/2, "HELLO", 0xF8);
    sleep_ms(2500);
    exit_graphics();
    return 0;
}