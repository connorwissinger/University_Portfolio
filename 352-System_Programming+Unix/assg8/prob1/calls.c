/*
* File: calls.c
* Author: Arsha Wissinger
* Purpose: Records how many times each phone number has talked to each other
* phone, and prints out how many times they have talked, if they have not
* talked to one another, checks if the numbers are connected and prints
* shortest path.
*/

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

struct node {
    char *num;
    int level;
    int queued;
    struct edge *edge;
    struct node *next;
};

struct edge {
    int count;
    struct node *node;
    struct edge *next;
};

struct queue {
    struct node *node;
    struct queue *next;
};

/*
* validateLine(*line) -- If line only contains 2 valid phone numbers
* return 1, else 0.
*/
int validateLine(char *line){
    int i=0;
    int retVal;
    char *first = malloc(13);
    char *second = malloc(13);
    char *test = malloc(13);
    if (first==NULL){
        fprintf(stderr,"mem error\n");
        return -1;
    }
    if (second==NULL){
        fprintf(stderr,"mem error\n");
        return -1;
    }
    if (test==NULL){
        fprintf(stderr,"mem error\n");
        return -1;
    }
    retVal=sscanf(line,"%13s %13s %13s",first, second, test);
    if (retVal==2){
        while (first[i]!='\0'){
            if (i==0||i==1||i==2||i==4||i==5||i==6||i==8||i==9||i==10||i==11){
                if (!(first[i]>='0'&&first[i]<='9')){
                    free(first);
                    free(second);
                    free(test);
                    return 0;
                }
            }
            if (i==3||i==7){
                if (first[i]!='-'){
                    free(first);
                    free(second);
                    free(test);
                    return 0;
                }
            }
            i++;
        }
        i=0;
        while (second[i]!='\0'){
            if (i==0||i==1||i==2||i==4||i==5||i==6||i==8||i==9||i==10||i==11){
                if (!(second[i]>='0'&&second[i]<='9')){
                    free(first);
                    free(second);
                    free(test);
                    return 0;
                }
            }
            if (i==3||i==7){
                if (second[i]!='-'){
                    free(first);
                    free(second);
                    free(test);
                    return 0;
                }
            }
            i++;
        }
    } else if(retVal==1||retVal>2) {
        free(first);
        free(second);
        free(test);
        return 0;
    } else {
        free(first);
        free(second);
        free(test);
        return -1;
    }
    free(first);
    free(second);
    free(test);
    return 1;
}

/*
* getNode(*head, *num) -- finds and returns node with number num.
* if found returns node, else NULL.
*/
struct node *getNode(struct node *head, char *num){
    while (head!=NULL){
        if (strcmp(head->num, num)==0){
            return head;
        }
        head=head->next;
    }
    return NULL;
}

/*
* numExists(*head, *node) -- checks if number exists in graph,
* return 1 if exists, else 0.
*/
int numExists(struct node *head, char *number){
    struct node *cur = head;
    while(cur!=NULL){
        if (cur->num!=NULL&&strcmp(cur->num,number)==0){
            return 1;
        }
        cur=cur->next;
    }
    return 0;
}

/*
* freeGraph(*head) -- frees all of the graph nodes and edges.
*/
void freeGraph(struct node *head){
    while (head!=NULL){
        struct node *node = head;
        head=head->next;
        struct edge *edge = node->edge;
        while (edge!=NULL){
            struct edge *temp = edge;
            edge=edge->next;
            free(temp);
        }
        free(node->num);
        free(node);
    }
}

/*
* addEdge(*start, *target) -- adds edge to graph from start to target.
*/
void addEdge(struct node *start, struct node *target){
    struct edge *edge=start->edge;
    while (edge!=NULL){
        if (strcmp(edge->node->num,target->num)==0){
            edge->count++;
            return;
        }
        edge=edge->next;
    }
    struct edge *newEdge=malloc(sizeof(struct edge));
    if (newEdge==NULL){
        fprintf(stderr,"mem error\n");
        return;
    }
    newEdge->node=target;
    newEdge->count=1;
    newEdge->next=start->edge;
    start->edge=newEdge;
}

/*
* addToGraph(*head, *first, *second) -- adds nodes to graph, connects edges,
* returns new head pointer.
*/
struct node *addToGraph(struct node *head, char *first, char *second){
    struct node *firstNode = getNode(head, first);
    struct node *secondNode = getNode(head, second);
    if (firstNode==NULL){
        firstNode=malloc(sizeof(struct node));
        firstNode->num=strdup(first);
        firstNode->edge=NULL;
        firstNode->queued=0;
        firstNode->level=0;
        firstNode->next=head;
        head=firstNode;
    }
    if (secondNode==NULL){
        secondNode=malloc(sizeof(struct node));
        secondNode->num=strdup(second);
        secondNode->edge=NULL;
        secondNode->queued=0;
        secondNode->level=0;
        secondNode->next=head;
        head=secondNode;
    }
    addEdge(firstNode,secondNode);
    addEdge(secondNode,firstNode);
    return head;
}

/*
* bfs(*head, *start, *target) -- breadth first search to find shortest path.
* returns size of path to target, -1 otherwise
*/
int bfs(struct node *head, char *startStr, char *targetStr) {
    struct node *start = NULL;
    struct node *target = NULL;
    for (struct node *cur = head;cur!=NULL;cur=cur->next) {
        if (strcmp(cur->num,startStr)==0){
            start=cur;
        }
        if (strcmp(cur->num,targetStr)==0){
            target=cur;
        }
        cur->queued=0;
        cur->level=0;
    }
    if (start==NULL || target==NULL) {
        return -1;
    }
    struct queue *qHead = malloc(sizeof(struct queue));
    if (qHead==NULL) {
        fprintf(stderr, "mem error\n");
        return -1;
    }
    qHead->node=start;
    qHead->next=NULL;
    struct queue *qTail = qHead;
    start->queued=1;
    start->level=0;
    while (qHead!=NULL) {
        struct queue *curQueue = qHead;
        struct node *curNode = curQueue->node;
        qHead=curQueue->next;
        if (strcmp(curNode->num,target->num)==0) {
            free(curQueue);
            free(qHead);
            return curNode->level-1;
        }
        for (struct edge *edge = curNode->edge;edge!=NULL;edge=edge->next) {
            struct node *nextNode = edge->node;
            if (nextNode->queued==0) {
                nextNode->queued=1;
                nextNode->level=curNode->level+1;
                struct queue *qNew = malloc(sizeof(struct queue));
                if (qNew==NULL) {
                    fprintf(stderr, "mem error\n");
                    return -1;
                }
                qNew->node=nextNode;
                qNew->next=NULL;
                if (qHead==NULL) {
                    qHead=qNew;
                    qTail=qNew;
                } else {
                    qTail->next=qNew;
                    qTail=qNew;
                }
            }
        }
        free(curQueue);
    }
    free(qHead);
    return -1;
}

/*
* printCalls(*head, *first, *second) -- adds a node to graph
*/
void printCalls(struct node *head, char *first, char *second){
    struct node *cur = head;
    while (cur!=NULL){
        if (strcmp(cur->num,first)==0){
            struct edge *curr = cur->edge;
            while (curr!=NULL){
                if (strcmp(curr->node->num,second)==0){
                    printf("Talked %d times\n", curr->count);
                    return;
                }
                curr=curr->next;
            }
        }
        cur=cur->next;
    }
    int num = bfs(head, first, second);
    if (num!=-1){
        printf("Connected through %d numbers\n", num);
    } else {
        printf("Not connected\n");
    }
}

int main(int argc, char *argv[]){
    int retVal, innerRetVal;
    int invalid = 0;
    FILE *input = stdin;
    size_t len = 0;
    char *line = NULL;
    struct node *head = NULL;
    if (argc==1){
        fprintf(stderr,"requires file arg\n");
        return 1;
    }
    char *first = malloc(13);
    char *second = malloc(13);
    char *test = malloc(13);
    if (first==NULL){
        fprintf(stderr,"mem error\n");
        return -1;
    }
    if (second==NULL){
        fprintf(stderr,"mem error\n");
        return -1;
    }
    if (test==NULL){
        fprintf(stderr,"mem error\n");
        return -1;
    }
    for (int i=1; argv[i]!=NULL; i++){
        input = fopen(argv[i], "r");
        if (input==NULL){
            fprintf(stderr, "file does not exist\n");
            invalid=1;
        }
        retVal = getline(&line, &len, input);
        while (retVal>0){
            innerRetVal=sscanf(line,"%13s %13s %13s",first, second, test);
            if (innerRetVal==2){
                head = addToGraph(head, first, second);
            }
            retVal = getline(&line, &len, input);
        }
        fclose(input);
    }
    free(line);
    line=NULL;
    len=0;
    retVal = getline(&line, &len, stdin);
    while (retVal > 0){
        int valid = validateLine(line);
        if (valid==1){
            innerRetVal=sscanf(line,"%13s %13s %13s",first, second, test);
            if (numExists(head, first)&&numExists(head, second)){
                if (strcmp(first,second)==0){
                    fprintf(stderr,"Numbers are same\n");
                } else {
                    printCalls(head, first, second);
                }
            } else {
                fprintf(stderr,"Phone not in graph\n");
            }
        } else if (valid==0) {
            fprintf(stderr,"line not valid\n");
            invalid=1;
        }
        retVal = getline(&line, &len, stdin);
    }
    free(first);
    free(second);
    free(test);
    free(line);
    freeGraph(head);
    if (retVal==-1 && invalid==0){
        return 0;
    } else {
        return 1;
    }
}