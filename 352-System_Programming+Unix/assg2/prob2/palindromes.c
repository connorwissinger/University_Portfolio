/*
* File: palindromes.c
* Author: Arsha Wissinger
* Purpose: Reads in a string, prints 1 if that string is a palindrome,
* 0 otherwise.
*/

#include <stdio.h>
#include <ctype.h>

int main(void){
    int retVal;
    int invalid = 0;
    char str[65];
    retVal = scanf("%64s", str);
    while (retVal > 0){
        int isPal = 1;
        int len = 0;
        // making upper chars lower, and checking for whitespace
        for (int i=0;str[i]!='\0';i++){
            if (str[i] == ' '){
                invalid = 1;
            }
            if (str[i]>='A' && str[i]<='Z'){
                str[i] = tolower(str[i]);
            }
            len++;
        }
        int j=len-1;
        // palindrome verification
        for (int i=0;i<len/2;i++){
            if (str[i] != str[j]){
                isPal = 0;
                break;
            }
            j--;
        }
        printf("%d\n", isPal);
        retVal = scanf("%64s", str);
    }
    if (retVal==-1 && invalid==0){
        return 0;
    } else {
        return 1;
    }
}