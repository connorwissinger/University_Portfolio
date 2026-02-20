/*
* File: sumDigits.c
* Author: Arsha Wissinger
* Purpose: Reads integers, prints the sum of its digits.
*/

#include <stdio.h>

int main(void){
    int n, retVal;
    int nonPos = 0;
    retVal = scanf("%d", &n);
    while (retVal > 0){
        int total = 0;
        if (n<=0){
            nonPos=1;
            fprintf(stderr, "non-positive or 0 input\n");
        } else {
            if (n>9){
                while (n>0){
                    total += n%10;
                    n = n/10;
                }
                printf("%d\n", total);
            } else {
                printf("%d\n", n);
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

