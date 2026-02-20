/*
* File: wordCount.c
* Author: Arsha Wissinger
* Purpose: Reads in a series of strings, prints the number of occurrences
* of each word.
*/

#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>
#include <string.h>

struct node {
    char *word;
    int num;
    struct node *next;
};

/*
* printStrings(*head) -- prints all strings from head to tail of linkedlist.
*/
void printStrings(struct node *head){
    while (head!=NULL){
        printf("%s %d\n", head->word, head->num);
        head=head->next;
    }
}

/*
* cleanStr(*str) -- cleans the string of nonalphabetic symbols
*/
void cleanStr(char *str){
    int i=0, j=strlen(str)-1;
    while (!((str[i]>='A' && str[i]<='Z')||(str[i]>='a'&&str[i]<='z'))&&str[i]!='\0'){
        i++;
    }
    while (!((str[j]>='A' && str[j]<='Z')||(str[j]>='a'&&str[j]<='z'))&&str[j]!='\0'&&j>=i){
        j--;
    }
    if (i>j){
        str[0]='\0';
        return;
    }
    int k = 0;
    for (;i<=j;i++){
        str[k]=str[i];
        k++;
    }
    str[k]='\0';
    i=0;
    while (str[i]!='\0'){
        if (str[i]>='A' && str[i]<='Z'){
            str[i]=tolower(str[i]);
        }
        i++;
    }
}

int main(void){
    int retVal;
    struct node *head = NULL;
    char str[129];
    retVal = scanf("%128s", str);
    while (retVal > 0){
        cleanStr(str);
        if (str[0]=='\0'){
            retVal = scanf("%128s", str);
            continue;
        }
        struct node *newNode = malloc(sizeof(struct node));
        if (newNode==NULL){
            fprintf(stderr, "Memory failure\n");
            return 1;
        }
        struct node *curr = head;
        int exists=0;
        while (curr!=NULL){
            if (strcmp(curr->word,str)==0){
                curr->num++;
                exists=1;
            }
            curr=curr->next;
        }
        if (exists!=1){
            newNode->word = strdup(str);
            newNode->num++;
            newNode->next = head;
            head = newNode;
        }
        retVal = scanf("%128s", str);
    }
    printStrings(head);
    if (retVal==-1){
        return 0;
    } else {
        return 1;
    }
}