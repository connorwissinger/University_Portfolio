/*
* File: linked.c
* Author: Arsha Wissinger
* Purpose: Read in commands, one per line, and use them to construct a 
* representation of the pages and links and to answer queries about whether two
* pages are connected by a chain of links.
*/

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

struct links {
    struct pages *page;
    struct links *next;
};

struct pages {
    char *name;
    int visited;
    struct pages *next;
    struct links *link;
};

/*
* isWhitespace(*line) -- checks if line is just whitespace, 1 if yes,
* 0 otherwise.
*/
int isWhitespace(char *line){
    int i=0;
    while (line[i]!='\n'&&line[i]!='\0'){
        if (line[i]!=' '){
            return 0;
        }
        i++;
    }
    return 1;
}

/*
* checkCommand(*line) -- checks which command the line is calling.
* returns 1 if addPages, 2 if addLinks, 3 if isConnected, -0 if invalid,
* -1 if whitespace
*/
int checkCommand(char *line){
    if (line[0]=='@'&&line[1]=='a'&&line[2]=='d'&&line[3]=='d'&&line[4]=='P'
        &&line[5]=='a'&&line[6]=='g'&&line[7]=='e'&&line[8]=='s'&&line[9]==' '){
        return 1;
    } else if (line[0]=='@'&&line[1]=='a'&&line[2]=='d'&&line[3]=='d'&&line[4]=='L'
        &&line[5]=='i'&&line[6]=='n'&&line[7]=='k'&&line[8]=='s'&&line[9]==' '){
        return 2;
    } else if (line[0]=='@'&&line[1]=='i'&&line[2]=='s'&&line[3]=='C'&&line[4]=='o'
        &&line[5]=='n'&&line[6]=='n'&&line[7]=='e'&&line[8]=='c'&&line[9]=='t'&&
        line[10]=='e'&&line[11]=='d'&&line[12]==' '){
        return 3;
    } else if (isWhitespace(line)){
        return -1;
    } else {
        return 0;
    }
}

/*
* pageExists(*head, *name) -- return 1 if page exists, 0 otherwise.
*/
int pageExists(struct pages *head, char *name){
    while (head!=NULL){
        if (strcmp(head->name,name)==0){
            return 1;
        }
        head=head->next;
    }
    return 0;
}

/*
* addPages(*head, *name) -- adds a page to the structure.
*/
struct pages *addPages(struct pages *head, char *name){
    struct pages *page = malloc(sizeof(struct pages));
    if (page==NULL){
        fprintf(stderr, "memory error\n");
        return NULL;
    }
    page->name=malloc(strlen(name)+1);
    if (page->name==NULL){
        fprintf(stderr, "memory error\n");
        return NULL;
    }
    strcpy(page->name, name);
    page->next=NULL;
    page->link=NULL;
    page->visited=0;
    if (head==NULL){
        return page;
    }
    struct pages *curr = head;
    while (curr->next!=NULL){
        curr=curr->next;
    }
    curr->next=page;
    return head;
}

/*
* addLinks(*head, *first, *second) -- adds a link to the given page name.
* returns 1 if error, 0 otherwise.
*/
int addLinks(struct pages *head, char *first, char *second){
    struct pages *curr = head;
    struct pages *tFirst = NULL;
    struct pages *tSecond = NULL;
    struct links *link = malloc(sizeof(struct links));
    if (link==NULL){
        fprintf(stderr, "memory error\n");
        return 1;
    }
    while (curr!=NULL){
        if (strcmp(curr->name, first)==0){
            tFirst=curr;
        }
        curr=curr->next;
    }
    if (tFirst==NULL){
        fprintf(stderr,"first file name does not exist\n");
        return 1;
    }
    curr=head;
    while (curr!=NULL){
        if (strcmp(curr->name, second)==0){
            tSecond=curr;
        }
        curr=curr->next;
    }
    if (tSecond==NULL){
        fprintf(stderr,"second file name does not exist\n");
        return 1;
    }
    link->page=tSecond;
    link->next=NULL;
    if (tFirst->link==NULL){
        tFirst->link=link;
    } else {
        struct links *cur = tFirst->link;
        while (cur->next!=NULL){
            cur=cur->next;
        }
        cur->next=link;
    }
    return 0;
}

/*
* dfs(*fromPage, *toPage) -- returns true if there is a path from fromPage
* to toPage, false otherwise.
*/
int dfs(struct pages *fromPage, struct pages *toPage){
    if (fromPage==toPage){
        return 1;
    }
    if (fromPage->visited==1){
        return 0;
    }
    fromPage->visited=1;
    struct links *curr = fromPage->link;
    while (curr!=NULL){
        if (curr->page->visited!=1&&dfs(curr->page,toPage)==1){
            return 1;
        }
        curr=curr->next;
    }
    return 0;
}

/*
* isConnected(*head, *first, *second) -- checks if two pages are connected,
* prints 1 to stdout if yes, 0 otherwise.
*/
void isConnected(struct pages *head, char *first, char *second){
    int pathExists = 0;
    struct pages *fromPage = NULL;
    struct pages *toPage = NULL;
    struct pages *curr = head;
    while (curr!=NULL){
        if (strcmp(curr->name,first)==0){
            fromPage = curr;
        } else if (strcmp(curr->name,second)==0){
            toPage = curr;
        }
        curr=curr->next;
    }
    if (fromPage==NULL||toPage==NULL){
        fprintf(stderr, "page does not exist\n");
        printf("0\n");
        return;
    }
    if (fromPage==toPage){
        printf("1\n");
        return;
    }
    pathExists=dfs(fromPage,toPage);
    printf("%d\n", pathExists);
    while(head!=NULL){
        head->visited=0;
        head=head->next;
    }
}

int main(int argc, char *argv[]){
    FILE *input = stdin;
    int invalid = 0,retVal = 0,innerRetVal = 0,commandCode = 0;
    size_t lineSize = 0;
    char *line = NULL, *linePointer = NULL;
    if (argc>1){
        input = fopen(argv[1], "r");
        if (input==NULL){
            fprintf(stderr, "file does not exist\n");
            return 1;
        }
    }
    retVal = getline(&line, &lineSize, input);
    linePointer = line;
    struct pages *head = NULL;
    while (retVal > 0){
        if ((commandCode=checkCommand(line))!=0){
            if (commandCode==-1){
                continue;
            }
            char *str = malloc(65*sizeof(char));
            char *source = malloc(65*sizeof(char));
            if (str==NULL||source==NULL){
                return 1;
            }
            int i=0;
            innerRetVal=sscanf(linePointer,"%64s",str);
            if (innerRetVal==1){
                linePointer+=strlen(str);
                while ((linePointer!=NULL&&*linePointer!='\0')&&(*linePointer==' '||*linePointer=='\n'||*linePointer=='\0')){
                    linePointer++;
                }
            }
            while (innerRetVal>0){
                if (i!=0){
                    if (commandCode==1){
                        if (pageExists(head, str)){
                            fprintf(stderr, "invalid page name\n");
                            invalid=1;
                        } else {
                            head = addPages(head, str);
                        }
                    } else if (commandCode==2){
                        if (i==1){
                            if (innerRetVal==1){
                                strcpy(source, str);
                            }
                        } else {
                            int temp = addLinks(head, source, str);
                            if (temp==1){
                                invalid=1;
                            }
                        }
                    } else if (commandCode==3){
                        if (i==1){
                            strcpy(source, str);
                        } else if (i==2){
                            if (sscanf(linePointer,"%64s",str)==-1){
                                isConnected(head, source, str);
                            } else {
                                fprintf(stderr,"More than 2 pages input\n");
                                invalid=1;
                                break;
                            }
                        }
                    }
                }
                innerRetVal=sscanf(linePointer,"%64s",str);
                if (innerRetVal>0){
                    linePointer+=strlen(str);
                    while ((linePointer!=NULL&&*linePointer!='\0')&&(*linePointer==' '||*linePointer=='\n'||*linePointer=='\0')){
                        linePointer++;
                    }
                }
                i++;
            }
            if ((innerRetVal==0||innerRetVal==-1)&& i==1&&commandCode==2){
                fprintf(stderr, "no source page linked\n");
                invalid=1;
            }
            free(str);
            free(source);
        } else {
            fprintf(stderr, "Invalid line\n");
            invalid = 1;
        }
        retVal = getline(&line, &lineSize, input);
        linePointer = line;
    }
    free(line);
    struct pages *curr = head;
    while (curr!=NULL){
        struct pages *temp = curr;
        curr=curr->next;
        free(temp->name);
        struct links *currLink = temp->link;
        while (currLink!=NULL){
            struct links *tempLink = currLink;
            currLink=currLink->next;
            free(tempLink);
        }
        free(temp);
    }
    if (retVal==-1 && invalid==0){
        return 0;
    } else {
        return 1;
    }
}