#ifndef MYMAKE_H
#define MYMAKE_H

#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>
#include <string.h>

struct command;
struct edge;
struct node;

typedef struct command {
    char *command;
    struct command *next;
}command;

typedef struct edge {
    struct node *node;
    struct edge *next;
}edge;

typedef struct node {
    char *name;
    int isTarget;
    int visited;
    struct command *command;
    struct edge *edge;
    struct node *next;
}node;

void freeGraph(node *head);
char *trim(char *str);
node *getNode(node *head, char *target);
void addCommand(node *target, char *command);
void addEdge(node *head, node *dependency);
node *addToGraph(node *head, char *target, int isTarget);
void printOutput(node *head);

#endif