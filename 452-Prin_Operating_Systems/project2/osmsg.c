/*
* File: osmsg.c
* Author: Arsha Wissinger
* Purpose: Uses the functions from sys.c to create a functional
* program call that would allow users to send and recieve messages
* utilizing syscalls.
*/

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

/*
* send_msg(*to, *msg, *from) -- The syscall function takes as its first 
* parameter the number that represents which system call we would like to make
* along with the message and recipient.
*/
int send_msg(char *to, char *msg, char *from){
    return syscall(451, to, msg, from);
}

/*
* get_msg(*to, *msg, *from) -- The syscall function takes as its first 
* parameter the number that represents which system call we would like to make
* along with the message and recipient.
*/
int get_msg(char *to, char *msg, char *from){
    return syscall(452, to, msg, from);
}

int main(int argc, char *argv[]){
    // if call is entirely incorrect
    if (argc<2){
        printf("Incorrect call, requires 2 or more args\n");
        return -1;
    }
    // if call is a send call
    if (strcmp(argv[1],"-s")==0){
        // if call is incorrect num of args for send
        if (argc<4){
            printf("Incorrect call, requires 4 args for send mode\n");
            return -1;
        }
        // create buffer for arg strings to and msg string
        char* toStr = malloc(256);
        char* msgStr = malloc(1024);
        if (toStr==NULL){
            fprintf(stderr, "memory error\n");
            return -1;
        }
        if (msgStr==NULL){
            fprintf(stderr, "memory error\n");
            return -1;
        }
        if (strlen(argv[2])>255){
            printf("'to' is too long\n");
            return -1;
        }
        if (strlen(argv[3])>1023){
            printf("'msg' is too long\n");
            return -1;
        }
        // copy arg strings onto buffers
        strcpy(toStr, argv[2]);
        strcpy(msgStr, argv[3]);
        char* from = getenv("USER");
        // sends message
        int returnVal = send_msg(toStr, msgStr, from);
        free(toStr);
        free(msgStr);
        // catch message sending error
        if (returnVal<0){
            printf("Error, message did not send\n");
            return -1;
        }
    // if call is a read call
    } else if (strcmp(argv[1],"-r")==0){
        // create buffer for from and msg strings
        char* from = malloc(256);
        char* msg = malloc(1024);
        char* to = getenv("USER");
        // recieves messages, loops until none left for user
        int returnVal = get_msg(to, msg, from);
        while (returnVal>=0){
            printf("%s said: \"%s\"\n", from, msg);
            // if last message was recieved
            if (returnVal==0){
                break;
            }
            returnVal = get_msg(to, msg, from);
        }
        free(from);
        free(msg);
        if (returnVal==-1){
            printf("No messages\n");
            return 0;
        }
        if (returnVal==-2){
            printf("Error, message could not be received\n");
            return -1;
        }
    // if call does not use -r or -s
    } else {
        printf("Incorrect call, incorrect -r or -s usage\n");
        return -1;
    }
    return 0;
}