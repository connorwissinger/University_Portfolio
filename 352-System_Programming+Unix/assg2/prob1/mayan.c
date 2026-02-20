/*
* File: mayan.c
* Author: Arsha Wissinger
* Purpose: Reads in a base-20 representation of a number and writes it 
* out as a base-10 (decimal) number.
*/

#include <stdio.h>

int main(void){
    int retVal;
    int invalid = 0;
    int tempInvalid;
    char str[7];
    retVal = scanf("%6s", str);
    while (retVal > 0){
        // checking for invalid input
        tempInvalid = 0;
        for (int i=0;str[i]!='\0';i++){
            if ((str[i] < 'a' || str[i] > 't') && (str[i] < 'A' || str[i] > 'T')){
                fprintf(stderr, "Invalid numeric or char input\n");
                invalid = 1;
                tempInvalid = 1;
                break;
            }
        }
        // if input is valid
        if (tempInvalid != 1){
            int total = 0;
            for (int i=0;str[i]!='\0';i++){
                if (str[i]>='A' && str[i]<='T'){
                    total*=20;
                    total+=(str[i]-'A');
                } else {
                    total*=20;
                    total+=(str[i]-'a');
                }
            }
            printf("%d\n", total);
        }
        retVal = scanf("%6s", str);
    }
    if (retVal==-1 && invalid==0){
        return 0;
    } else {
        return 1;
    }
}