/*
* File: mymake.c
* Author: Arsha Wissinger
* Purpose: Reads in a file specifying dependencies and rules as in
* make constructing a dependency tree and then traversing the tree 
* starting with some specified target.
*/

#include "mymake.h"


/*
* freeGraph(*head) -- frees all of the graph nodes, edges, and commands.
*/
void freeGraph(node *head){
    while (head!=NULL){
        node *node = head;
        head=head->next;
        struct edge *edge = node->edge;
        while (edge!=NULL){
            struct edge *temp = edge;
            edge=edge->next;
            free(temp);
        }
        command *cur=node->command;
        while (cur!=NULL){
            command *temp=cur;
            cur=cur->next;
            free(temp->command);
            free(temp);
        }
        free(node->name);
        free(node);
    }
}

/*
* trim(*str) -- trims the whitespace, tab, and newline chars off a string
*/
char *trim(char *str){
    while (isspace(*str)){
        str++;
    }
    int end=strlen(str)-1;
    while (end>=0 && isspace(str[end])) {
        str[end]='\0';
        end--;
    }
    return str;
}

/*
* getNode(*head, *target) -- finds and returns node with str target.
* if found returns node, else NULL.
*/
struct node *getNode(node *head, char *target){
    while (head!=NULL){
        if (strcmp(head->name, target)==0){
            return head;
        }
        head=head->next;
    }
    return NULL;
}

/*
* addCommand(*target, *command) -- adds a command to target node.
*/
void addCommand(node *target, char *command){
    struct command *newCommand = calloc(1,sizeof(struct command));
    if (newCommand==NULL){
        fprintf(stderr,"Memory error\n");
        exit(1);
    }
    newCommand->command=strdup(command);
    newCommand->next=NULL;
    if (target->command==NULL){
        target->command=newCommand;
    } else {
        struct command *cur = target->command;
        while (cur->next!=NULL){
            cur=cur->next;
        }
        cur->next=newCommand;
    }
}

/*
* addEdge(*head, *dependency) -- adds edge to graph.
*/
void addEdge(node *head, node *dependency){
    edge *newEdge=calloc(1,sizeof(edge));
    if (newEdge==NULL){
        fprintf(stderr,"Memory error\n");
        exit(1);
    }
    newEdge->node=dependency;
    newEdge->next=NULL;
    if (head->edge==NULL){
        head->edge=newEdge;
    } else {
        edge *cur=head->edge;
        while (cur->next!=NULL){
            cur=cur->next;
        }
        cur->next=newEdge;
    }
}

/*
* addToGraph(*head, *target, isTarget) -- adds node to graph.
*/
node *addToGraph(node *head, char *target, int isTarget){
    target=trim(target);
    node *cur=getNode(head, target);
    if (cur!=NULL){
        if (cur->isTarget==1 && isTarget==1){
            fprintf(stderr, "Word cant appear as target for more than one rule\n");
            exit(1);
        }
        if (isTarget){
            cur->isTarget=1;
        }
        return head;
    }
    node *newNode=calloc(1,sizeof(node));
    if (newNode==NULL){
        fprintf(stderr, "Memory error\n");
        exit(1);
    }
    newNode->name=strdup(target);
    newNode->edge=NULL;
    newNode->visited=0;
    newNode->isTarget=isTarget;
    newNode->next=head;
    return newNode;
}

/*
* printOutput(*head) -- prints the graph in a post-order traversal
*/
void printOutput(node *head){
    if (head->visited==1||head==NULL){
        return;
    }
    head->visited=1;
    edge *cur = head->edge;
    while (cur!=NULL){
        printOutput(cur->node);
        cur=cur->next;
    }
    printf("%s\n", head->name);
    command *curr=head->command;
    while (curr!=NULL){
        printf("  %s\n",curr->command);
        curr=curr->next;
    }
}

int main(int argc, char *argv[]){
    int retVal, innerRetVal;
    FILE *input = stdin;
    size_t len = 0;
    char *line = NULL;
    node *head = NULL;
    if (argc!=3){
        fprintf(stderr,"Incorrect call\n");
        exit(1);
    }
    input = fopen(argv[1], "r");
    if (input==NULL){
        fprintf(stderr, "file does not exist\n");
        exit(1);
    }
    node *last = NULL;
    retVal = getline(&line, &len, input);
    while (retVal>0){
        char *lineCopy=strdup(line);
        int isSpace=1;
        for (int i=0;lineCopy[i]!='\0';i++){
            if (!isspace(lineCopy[i])){
                isSpace=0;
            }
            if (lineCopy[i]=='\n'){
                lineCopy[i]='\0';
                break;
            }
        }
        if (isSpace){
            free(lineCopy);
            retVal = getline(&line, &len, input);
            continue;
        }
        if (lineCopy[0]=='\t'){
            if (last!=NULL){
                int i=0;
                while (isspace(lineCopy[i])){
                    i++;
                }
                if (lineCopy[i]!='\0'&&lineCopy[i]!='\n'){
                    addCommand(last, &lineCopy[i]);
                }
            } else {
                fprintf(stderr, "Command must have target\n");
                free(lineCopy);
                free(line);
                exit(1);
            }
        } else {
            int i=0;
            while (lineCopy[i]!='\0'&&lineCopy[i]!=':'){
                i++;
            }
            if (lineCopy[i]=='\0'){
                fprintf(stderr,"No dependencies found\n");
                free(lineCopy);
                free(line);
                fclose(input);
                exit(1);
            }
            lineCopy[i]='\0';
            char *target = strdup(lineCopy);
            head = addToGraph(head, target, 1);
            last = getNode(head, target);
            i++;
            char *cmd = malloc(65);
            if (cmd==NULL){
                fprintf(stderr, "Memory error\n");
                free(lineCopy);
                free(line);
                free(target);
                fclose(input);
                exit(1);
            }
            innerRetVal=sscanf(&lineCopy[i],"%64s", cmd);
            while (innerRetVal>0){
                char *dependency = strdup(cmd);
                head=addToGraph(head, dependency, 0);
                node *targetNode=getNode(head,target);
                node *dependencyNode=getNode(head,dependency);
                if (targetNode!=NULL && dependencyNode!=NULL){
                    addEdge(targetNode, dependencyNode);
                }
                free(dependency);
                while (isspace(lineCopy[i])){
                    i++;
                }
                while (lineCopy[i]!='\0'&&!isspace(lineCopy[i])){
                    i++;
                }
                innerRetVal=sscanf(&lineCopy[i],"%64s", cmd);
            }
            free(cmd);
            free(target);
        }
        free(lineCopy);
        retVal = getline(&line, &len, input);
    }
    fclose(input);
    node *targetNode=getNode(head, argv[2]);
    if (targetNode==NULL){
        fprintf(stderr, "Target does not exist\n");
        free(line);
        freeGraph(head);
        exit(1);
    }
    printOutput(targetNode);
    free(line);
    freeGraph(head);
    if (retVal==-1){
        return 0;
    } else {
        return 1;
    }
}