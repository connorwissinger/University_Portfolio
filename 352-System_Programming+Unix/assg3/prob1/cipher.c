/*
* File: cipher.c
* Author: Arsha Wissinger
* Purpose: Reads in, from stdin, a decimal integer N followed by zero or more 
* alphanumeric strings. Each alphanumeric string will be rotated by the amount
* N and the result S printed to stdout using the statement.
*/

#include <stdio.h>
#include <ctype.h>

/*
* rotate(char, num) -- rotates the letter num times, returns the rotated char.
* If num is negative it will rotate counterclockwise, if positive clockwise.
*/
char rotate(char letter, int num){
    if (letter>='A' && letter<='Z'){
        int alphabetIndex = (letter - 'A' + num);
        // add 26 and % again to account for negative indices
        return 'A' + ((alphabetIndex % 26 + 26) % 26);
    } else {
        int alphabetIndex = (letter - 'a' + num);
        return 'a' + ((alphabetIndex % 26 + 26) % 26);
    }
}

int main(void){
    int tempInvalid, retVal, num;
    int invalid = 0;
    char str[65];
    retVal = scanf("%d", &num);
    if (retVal == 0){
        fprintf(stderr, "Invalid numeric input\n");
        return 1;
    } else if (retVal == -1){
        return 0;
    } else {
        retVal = scanf("%64s", str);
        while (retVal > 0){
            // checking for invalid input
            tempInvalid = 0;
            for (int i=0;str[i]!='\0';i++){
                if (isalnum(str[i]) == 0){
                    fprintf(stderr, "Invalid numeric or char input\n");
                    invalid = 1;
                    tempInvalid = 1;
                }
            }
            if (tempInvalid != 1){
                for (int i=0;str[i]!='\0';i++){
                    if ((str[i]>='A' && str[i]<='Z') || (str[i]>='a' && str[i]<='z')){
                        str[i] = rotate(str[i],num);
                    }
                }
                printf("%s\n", str);
            }
            retVal = scanf("%64s", str);
        }
        if (retVal==-1 && invalid==0){
            return 0;
        } else {
            return 1;
        }
    }
}