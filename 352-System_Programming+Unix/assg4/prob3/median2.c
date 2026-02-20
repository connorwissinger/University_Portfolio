/*
* File: median.c
* Author: Arsha Wissinger
* Purpose: Calulates the median of a list of numbers. Takes inputs from
* stdin.
*/

#include <stdio.h>
#include <stdlib.h>

struct node {
    int val;
    struct node *next;
};

/*
* bubbleSort(*head) -- uses bubblesort algorithm to sort int linked-list
*/
struct node *bubbleSort(struct node *head){
    int x = 1;
    while (x!=0){
        x=0;
        struct node *curNode = head;
        while (curNode != NULL){
            if (curNode->next != NULL){
                if (curNode->val > curNode->next->val){
                    int temp = curNode->val;
                    curNode->val = curNode->next->val;
                    curNode->next->val = temp;
                    x++;
                }
            }
            curNode = curNode->next;
        }
    }
    return head;
}

/*
* printMed(*head, size) -- prints the median of an integer linked-list
*/
void printMed(struct node *head, int size){
    struct node *curNode = head;
    float median;
    if (size%2==0){
        int x = 0;
        while (x < (size/2)-1){
            curNode = curNode->next;
            x++;
        }
        int first = curNode->val;
        int second = curNode->next->val;
        median = ((float)first+second)/2;
    } else {
        int x = 0;
        while (x < size/2){
            curNode = curNode->next;
            x++;
        }
        median = curNode->val;
    }
    printf("%.1f\n", median);
}

int main(void){
    int num;
    struct node *head = NULL;
    int z = 0;
    int retVal = 1;
    while (retVal > 0){
        retVal = scanf("%d", &num);
        if (retVal == 1){
            struct node *newNode = malloc(sizeof(struct node));
            if (newNode==NULL){
                fprintf(stderr, "Memory failure\n");
                return 1;
            }
            newNode->val = num;
            newNode->next = head;
            head = newNode;
            z++;
        }
    }
    if (z!=0){
        if (retVal!=-1){
            fprintf(stderr, "Non-integer entered\n");
        }
        head = bubbleSort(head);
        printMed(head, z);
    } else {
        fprintf(stderr, "No integers read\n");
        return 1;
    }
    if (retVal==-1){
        return 0;
    } else {
        return 1;
    }
}