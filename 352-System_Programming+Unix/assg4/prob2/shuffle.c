/*
* File: shuffle.c
* Author: Arsha Wissinger
* Purpose: Reads in 0 or more lines from stdin, riffle shuffles
* the sets and prints the output to stdout, one per line.
*/

#include <stdio.h>
#include <stdlib.h>

/*
* validateLine(*line) -- If line only contains digits and whitespace
* return 1, else 0.
*/
int validateLine(char *line){
    int i=0;
    while (line[i]!='\0'){
        if (line[i]=='0' || line[i]=='1' || line[i]=='2' || line[i]=='3' || line[i]=='4' || line[i]=='5' || line[i]=='6' || line[i]=='7' || line[i]=='8' || line[i]=='9'){
        } else {
            if (line[i]!=' ' && line[i]!='\n'){
                return 0;
            }
        }
        i++;
    }
    return 1;
}

int main(void){
    int retVal, innerVal;
    char *first = NULL, *second = NULL;
    size_t secondLen = 0, firstLen = 0;
    retVal = getline(&first, &firstLen, stdin);
    if (retVal == -1){
        fprintf(stderr, "Invalid input\n");
        return 1;
    }
    retVal = getline(&second, &secondLen, stdin);
    if (retVal == -1){
        fprintf(stderr, "Invalid input\n");
        return 1;
    }
    int firstValid = validateLine(first);
    int secondValid = validateLine(second);
    if (firstValid==0 || secondValid==0){
        if (firstValid==0 && secondValid==0){
            fprintf(stderr, "Both lines invalid\n");
            return 1;
        } else if (firstValid==0){
            fprintf(stderr, "First line invalid\n");
            return 1;
        } else {
            fprintf(stderr, "Second line invalid\n");
            return 1;
        }
    }
    char *firstIndex = first, *secondIndex = second;
    int evenOdd = 0;
    while ((*firstIndex!='\0' && *firstIndex!='\n') || (*secondIndex!='\0' && *secondIndex!='\n')){
        int curVal;
        if (evenOdd%2==0 || *secondIndex=='\0'){
            innerVal = sscanf(firstIndex, "%d", &curVal);
            if (innerVal > 0){
                printf("%d\n", curVal);
            }
            while (*firstIndex!=' ' && *firstIndex!='\n' && *firstIndex!='\0'){
                firstIndex++;
            }
            while (*firstIndex==' ' && *firstIndex!='\n' && *firstIndex!='\0'){
                firstIndex++;
            }
        } else {
            innerVal = sscanf(secondIndex, "%d", &curVal);
            if (innerVal > 0){
                printf("%d\n", curVal);
            }
            while (*secondIndex!=' ' && *secondIndex!='\n' && *secondIndex!='\0'){
                secondIndex++;
            }
            while (*secondIndex==' ' && *secondIndex!='\n' && *secondIndex!='\0'){
                secondIndex++;
            }
        }
        evenOdd++;
    }
    return 0;
}