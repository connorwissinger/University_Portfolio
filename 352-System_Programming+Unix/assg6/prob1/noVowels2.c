/*
* File: noVowels2.c
* Author: Arsha Wissinger
* Purpose: read in a sequence of words from the input stream, group them into
* sets where each set consists of words that are noVowel matches of each other, 
* and print out the resulting words one group per line as specified below.
*/

#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>
#include <string.h>

struct wordNode {
    char *word;
    struct wordNode *wordNext;
};

struct headNode {
    char *word;
    struct wordNode *wordNext;
    struct headNode *headNext;
};

/*
* printResult(*head) -- prints each group of noVowels on a seperate line.
*/
void printResult(struct headNode *head){
    struct headNode *curr = head;
    while (curr!=NULL){
        printf("%s ",curr->word);
        struct wordNode *currWord = curr->wordNext;
        while (currWord!=NULL){
            printf("%s ",currWord->word);
            currWord = currWord->wordNext;
        }
        printf("\n");
        curr = curr->headNext;
    }
}

/*
* noVowel(*word) -- returns word without vowels.
*/
char *noVowel(char *word){
    int j=0;
    char *result = malloc(strlen(word)+1);
    if (result==NULL){
        fprintf(stderr,"Memory error");
        return NULL;
    }
    for (int i=0;word[i]!='\0';i++){
        char curr = tolower(word[i]);
        if (curr!='a'&&curr!='e'&&curr!='i'&&curr!='o'&&curr!='u'){
            result[j]=word[i];
            j++;
        }
    }
    result[j]='\0';
    return result;
}

/*
* isWord(char *word) -- checks if words is valid word.
* return 1 if valid, 0 otherwise.
*/
int isWord(char *word){
    for (int i=0;word[i]!='\0';i++){
        if (!((word[i]>='A' && word[i]<='Z')||(word[i]>='a' && word[i]<='z'))){
            return 0;
        }
    }
    return 1;
}

/*
* isNoVowelMatch(*first, *second) -- checks if two words are noVowel matches.
* return 1 if match, 0 otherwise.
*/
int isNoVowelMatch(char *first, char *second){
    char *firstNoVowel = noVowel(first);
    char *secondNoVowel = noVowel(second);
    int firstLen = strlen(firstNoVowel);
    int secondLen = strlen(secondNoVowel);
    if (firstLen!=secondLen){
        return 0;
    }
    for (int i=0;i<firstLen;i++){
        if (tolower(firstNoVowel[i])!=tolower(secondNoVowel[i])){
            return 0;
        }
    }
    return 1;
}

/*
* existsHead(*head) -- checks if noVowel head exists, returns 1 if yes, else 0.
*/
int existsHead(struct headNode *head, char *word){
    struct headNode *curr = head;
    while (curr!=NULL){
        if (isNoVowelMatch(curr->word,word)){
            return 1;
        }
        curr = curr->headNext;
    }
    return 0;
}

/*
* addWordNode(*head, *node) -- adds a wordNode to the end of an existing headNode.
*/
void addWordNode(struct headNode *head, struct wordNode *node){
    struct headNode *curr = head;
    while (curr!=NULL){
        if (isNoVowelMatch(curr->word,node->word)){
            struct wordNode *wordCurr = curr->wordNext;
            if (wordCurr==NULL){
                curr->wordNext=node;
                return;
            }
            while (wordCurr->wordNext!=NULL){
                wordCurr = wordCurr->wordNext;
            }
            wordCurr->wordNext = node;
            return;
        }
        curr = curr->headNext;
    }
}

int main(void){
    int retVal;
    int invalid = 0;
    char str[65];
    retVal = scanf("%64s", str);
    struct headNode *head = NULL;
    struct headNode *curr = NULL;
    while (retVal > 0){
        if (isWord(str)){
            if (head==NULL){
                head = malloc(sizeof(struct headNode));
                if (head==NULL){
                    fprintf(stderr, "Memory failure\n");
                    return 1;
                }
                head->word=malloc(strlen(str)+1);
                strcpy(head->word,str);
                head->headNext=NULL;
                head->wordNext=NULL;
                curr = head;
            } else {
                if (existsHead(head,str)){
                    struct wordNode *node = malloc(sizeof(struct wordNode));
                    if (node==NULL){
                        fprintf(stderr, "Memory failure\n");
                        return 1;
                    }
                    node->word=malloc(strlen(str)+1);
                    strcpy(node->word,str);
                    node->wordNext=NULL;
                    addWordNode(head,node);
                } else {
                    struct headNode *node = malloc(sizeof(struct headNode));
                    if (node==NULL){
                        fprintf(stderr, "Memory failure\n");
                        return 1;
                    }
                    node->word=malloc(strlen(str)+1);
                    strcpy(node->word,str);
                    node->headNext = NULL;
                    node->wordNext=NULL;
                    curr->headNext = node;
                    curr = node;
                }
            }
        } else {
            fprintf(stderr,"Invalid word\n");
            invalid = 1;
        }
        retVal = scanf("%64s", str);
    }
    printResult(head);
    if (retVal==-1 && invalid==0){
        return 0;
    } else {
        return 1;
    }
}