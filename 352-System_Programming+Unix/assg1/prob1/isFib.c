/*
* File: isFib.c
* Author: Arsha Wissinger
* Purpose: Reads integers, prints "N is fib" if the number is a fibonacci number
* or "N is not fib" otherwise.
*/

#include <stdio.h>

/*
* isFib(num) -- returns 1 if the number is a fibonacci number, 0 otherwise.
* This function assumes the input is greater than 0.
*/
int isFib(int num){
    int first = 0;
    int second = 1;
    while (second < num){
        int temp = second;
        second += first;
        first = temp;
    }
    if (second==num){
        return 1;
    } else {
        return 0;
    }
}

int main(void){
    int n, retVal;
    int nonPos = 0;
    retVal = scanf("%d", &n);
    while (retVal > 0){
        if (n<=0){
            nonPos=1;
            fprintf(stderr, "non-positive or 0 input\n");
        } else {
            if (isFib(n)==1){
                printf("%d is fib\n", n);
            } else {
                printf("%d is not fib\n", n);
            }
        }
        retVal = scanf("%d", &n);
    }
    if (retVal == 0){
        fprintf(stderr, "invalid input\n");
        return 1;
    } else if (retVal==-1 && nonPos==0){
        return 0;
    } else {
        return 1;
    }
}

