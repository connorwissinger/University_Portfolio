/*
* File: noVowels.c
* Author: Arsha Wissinger
* Purpose: reads a series of strings, the first being the base pattern, 
* and writes out the strings that are the same if the vowels are removed.
*/

#include <stdio.h>
#include <ctype.h>

int main(void){
    int retVal, tempInvalid, h, j, k;
    int invalid = 0;
    char str[65], noVowelStart[65], noVowelStr[65], temp[65];
    retVal = scanf("%64s", str);
    for (h=0;str[h]!='\0';h++){
        temp[h]=str[h];
    }
    temp[h]='\0';
    // handle EOF before input
    if (retVal == -1){
        return 1;
    }
    // check valid first string, and make lower
    for (int i=0;str[i]!='\0';i++){
        if (!((str[i]>='A' && str[i]<='Z')||(str[i]>='a' && str[i]<='z'))){
            fprintf(stderr, "Invalid input\n");
            return 1;
        } else {
            if (str[i]>='A' && str[i]<='Z'){
                str[i] = tolower(str[i]);
            }
        }
    }
    // get noVowels version of first string
    j=0;
    for (int i=0;str[i]!='\0';i++){
        if (str[i]!='a'&&str[i]!='e'&&str[i]!='i'&&str[i]!='o'&&str[i]!='u'){
            noVowelStart[j]=str[i];
            j++;
        }
    }
    noVowelStart[j] = '\0';
    while (retVal > 0){
        tempInvalid=0;
        // making upper chars lower, and checking for invalid chars
        for (int i=0;str[i]!='\0';i++){
            if (!((str[i]>='A' && str[i]<='Z')||(str[i]>='a' && str[i]<='z'))){
                fprintf(stderr, "Invalid input\n");
                invalid = 1;
                tempInvalid = 1;
            } else {
                if (str[i]>='A' && str[i]<='Z'){
                    str[i] = tolower(str[i]);
                }
            }
        }
        // if valid string, take out vowels and compare
        if (tempInvalid==0){
            k=0;
            for (int i=0;str[i]!='\0';i++){
                if (str[i]!='a'&&str[i]!='e'&&str[i]!='i'&&str[i]!='o'&&str[i]!='u'){
                    noVowelStr[k]=str[i];
                    k++;
                }
            }
            noVowelStr[k] = '\0';
            int same = 1;
            for (int i=0;noVowelStart[i]!='\0';i++){
                if (noVowelStart[i] != noVowelStr[i]){
                    same = 0;
                }
            }
            if (same==1){
                printf("%s\n", temp);
            }
        }
        retVal = scanf("%64s", str);
        for (h=0;str[h]!='\0';h++){
            temp[h]=str[h];
        }
        temp[h]='\0';
    }
    if (retVal==-1 && invalid==0){
        return 0;
    } else {
        return 1;
    }
}