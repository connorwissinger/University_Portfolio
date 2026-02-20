/*
* File: splitString.c
* Author: Arsha Wissinger
* Purpose: Reads in a sequence of strings using scanf() and looks 
* for the dash character, ‘-‘, which it uses as a separator. It then 
* prints the portions of the string separated by dashes on separate lines.
*/

#include <stdio.h>

/*
* printWord(*head, *tail) -- 
* Prints word from head pointer to tail pointer.
*/
void printWord(char *head, char *tail){
    for (;head<tail;head++){
        printf("%c", *head);
    }
    printf("\n");
}

int main(void){
    int retVal;
    char *head, *tail;
    char str[256];
    retVal = scanf("%255s", str);
    while (retVal > 0){
        head = str;
        tail = str;
        while(*tail!='\0'){
            if (*tail=='-'){
                if (head!=tail && *head!='-'){
                    printWord(head, tail);
                }
                for (int i=0;tail[i]!='-' && tail[i]!='\0';i++){
                    tail++;
                }
                head=tail+1;
            }
            tail++;
        }
        if (head!=tail && *head!='-'){
            printWord(head, tail);
        }
        retVal = scanf("%255s", str);
    }
    if (retVal==-1){
        return 0;
    } else {
        return 1;
    }
}