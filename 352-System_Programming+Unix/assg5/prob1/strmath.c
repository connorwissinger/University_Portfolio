/*
* File: strmath.c
* Author: Arsha Wissinger
* Purpose: Reads in three strings, one per line from stdin, converts the 
* strings to integers to use in integer math. First string is add or sub,
* string two and three are the numerical inputs we will be using for the
* calculation.
*/

#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>
#include <string.h>

/*
* validateFirst(*line) -- If line only contains add or sub return 1, 
* else 0.
*/
int validateFirst(char *line){
    if (line[3]=='\n'){
        line[3]='\0';
    }
    if (strcmp(line,"add")==0){
        return 1;
    } else if (strcmp(line,"sub")==0){
        return 2;
    }
    return 0;
}

/*
* validateLine(*line) -- If line only contains digits return 1, else 0.
*/
int validateLine(char *line){
    int i=0;
    while (line[i]!='\0' && line[i]!='\n'){
        if (!(line[i]>='0'&&line[i]<='9')){
            return 0;
        }
        i++;
    }
    return 1;
}

/*
* addLine(*second, *third) -- adds the second and third line inputs,
* returns char array for result.
*/
char *addLine(char *second, char *third){
    int i=0,carry=0,front,back;
    char *result;
    int secondLen = strlen(second);
    int thirdLen = strlen(third);
    if (secondLen>thirdLen){
        result = malloc(secondLen+2);
        if (result==NULL){
            return NULL;
        }
    } else {
        result = malloc(thirdLen+2);
        if (result==NULL){
            return NULL;
        }
    }
    while (secondLen>0 || thirdLen>0){
        int secondDigit = second[secondLen-1]-'0';
        int thirdDigit = third[thirdLen-1]-'0';
        int addDigit = secondDigit+thirdDigit+carry;
        if (addDigit>=10){
            addDigit-=10;
            carry=1;
        } else {
            carry=0;
        }
        result[i]=addDigit+'0';
        i++;
        secondLen--;
        thirdLen--;
    }
    if (carry==1){
        result[i]='1';
        i++;
    }
    result[i]='\0';
    // make sure to flip string
    front=0;
    back=i-1;
    while (front<back){
        char temp = result[front];
        result[front]=result[back];
        result[back] = temp;
        front++;
        back--;
    }
    return result;
}

/*
* subLine(*second, *third) -- subtracts the second and third line inputs,
* returns char array for result.
*/
char *subLine(char *second, char *third){
    int i=0,carry=0,front,back;
    char *result;
    int secondLen = strlen(second);
    int thirdLen = strlen(third);
    if (secondLen>thirdLen){
        result = malloc(secondLen+2);
        if (result==NULL){
            return NULL;
        }
        front=0;
    } else if (secondLen<thirdLen){
        result = malloc(thirdLen+2);
        if (result==NULL){
            return NULL;
        }
        result[0]='-';
        front=1;
        i++;
    } else {
        result = malloc(2);
        if (result==NULL){
            return NULL;
        }
        result[0]='0';
        result[1]='\0';
        return result;
    }
    while (secondLen>0 || thirdLen>0){
        int secondDigit = second[secondLen-1]-'0';
        int thirdDigit = third[thirdLen-1]-'0';
        int subDigit = secondDigit-thirdDigit-carry;
        if (subDigit<0){
            subDigit+=10;
            carry=1;
        } else {
            carry=0;
        }
        result[i]=subDigit+'0';
        i++;
        secondLen--;
        thirdLen--;
    }
    result[i]='\0';
    // make sure to flip string
    back=i-1;
    while (front<back){
        char temp = result[front];
        result[front]=result[back];
        result[back] = temp;
        front++;
        back--;
    }
    return result;
}

/*
* cleanStr(char *line) -- changes all newline characters to '\0'
*/
void cleanStr(char *line){
    for (int i=0;i<strlen(line);i++){
        if (line[i]=='\n'){
            line[i]='\0';
        }
        if (line[i]==' '&& (line[i+1]!='\0' || line[i+1]!='\n')){
            line[i]=line[i+1];
            line[i+1]=' ';
        } else if (line[i]==' ' && (line[i+1]!='\0' || line[i+1]!='\n')){
            if (line[i+1]=='\0'){
                line[i]='\0';
            } else {
                line[i]='\n';
            }
        }
    }
}

int main(void){
    int retVal;
    char *first = NULL, *second = NULL, *third = NULL;
    size_t secondLen = 0, firstLen = 0, thirdLen = 0;
    retVal = getline(&first, &firstLen, stdin);
    if (retVal == -1){
        fprintf(stderr, "Invalid input\n");
        return 1;
    }
    int addOrSub = validateFirst(first);
    if (addOrSub==0){
        fprintf(stderr, "First line invalid\n");
        return 1;
    }
    retVal = getline(&second, &secondLen, stdin);
    if (retVal == -1){
        fprintf(stderr, "Invalid input\n");
        return 1;
    }
    retVal = getline(&third, &thirdLen, stdin);
    if (retVal == -1){
        fprintf(stderr, "Invalid input\n");
        return 1;
    }
    int secondValid = validateLine(second);
    int thirdValid = validateLine(third);
    if (secondValid==0 || thirdValid==0){
        if (secondValid==0 && thirdValid==0){
            fprintf(stderr, "Both lines invalid\n");
            return 1;
        } else if (secondValid==0){
            fprintf(stderr, "Second line invalid\n");
            return 1;
        } else {
            fprintf(stderr, "Third line invalid\n");
            return 1;
        }
    }
    while (*second=='0'&&*(second+1)!='\0'){
        second++;
    }
    char *secondCpy = strdup(second);
    while (*third=='0'&&*(third+1)!='\0'){
        third++;
    }
    char *thirdCpy = strdup(third);
    cleanStr(secondCpy);
    cleanStr(thirdCpy);
    if (addOrSub==1){
        printf("%s\n",addLine(secondCpy,thirdCpy));
    } else {
        printf("%s\n",subLine(secondCpy,thirdCpy));
    }
    return 0;
}