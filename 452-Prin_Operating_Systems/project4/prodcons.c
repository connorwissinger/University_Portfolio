/*
* File: prodcons.c
* Author: Arsha Wissinger
* Purpose: Implements the DIY semaphores. Uses syscalls, seminit,
* down, and up.
*/

#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/mman.h>
#include <sys/syscall.h>

struct csc452_sem{
    int value;
    void *lock;
    void *head;
    void *tail;
};

/*
* seminit(*sem, value) -- Calls syscall sys_csc452_seminit
* which initializes our semaphore.
*/
int seminit(struct csc452_sem *sem, int value){
    return syscall(451, sem, value);
}

/*
* down(*sem) -- Calls syscall sys_csc452_down
* which enqueues a new producer's production.
*/
int down(struct csc452_sem *sem){
    return syscall(452, sem);
}

/*
* up(*sem) -- Calls syscall sys_csc452_up
* which dequeues a produced production.
*/
int up(struct csc452_sem *sem){
    return syscall(453, sem);
}

int main(int argc, char *argv[]){
    if (argc!=4){
        printf("Incorrect call, wrong number of arguments\n");
        exit(1);
    }

    // convert all params from string to int
    int numProducers = atoi(argv[1]);
    int numConsumers = atoi(argv[2]);
    int bufferSize = atoi(argv[3]);

    if (bufferSize<=0){
        fprintf(stderr, "Error, incorrect buffer param, cant have <=0 buffer\n");
        exit(1);
    }
    if (numProducers<=0){
        fprintf(stderr, "Error, incorrect producers param, cant have <=0 producers\n");
        exit(1);
    }
    if (numConsumers<=0){
        fprintf(stderr, "Error, incorrect consumers param, cant have <=0 consumers\n");
        exit(1);
    }

    // initialize shared memory
    size_t numRam = sizeof(int)*bufferSize+sizeof(int)*3+sizeof(struct csc452_sem)*3;
    void *ptr = mmap(NULL, numRam, PROT_READ|PROT_WRITE, MAP_SHARED|MAP_ANONYMOUS, -1, 0);
    if (ptr==MAP_FAILED){
        fprintf(stderr, "Error, mmap failed\n");
        exit(1);
    }

    // divide mmap'd memory and initialize indices
    int *buffer = (int*)ptr;
    int *prod = (int*)(buffer+bufferSize);
    int *cons = prod+1;
    int *next = cons+1;
    struct csc452_sem *mutex = (struct csc452_sem*)(next+1);
    struct csc452_sem *prod_cond = mutex+1;
    struct csc452_sem *cons_cond = prod_cond+1;
    *prod=0;
    *cons=0;
    *next=0;

    // initialize semaphores
    if (seminit(mutex, 1)==-1){
        fprintf(stderr, "Error, seminit mutex failed\n");
        exit(1);
    }
    if (seminit(prod_cond, bufferSize)==-1){
        fprintf(stderr, "Error, seminit prod_cond failed\n");
        exit(1);
    }
    if (seminit(cons_cond, 0)==-1){
        fprintf(stderr, "Error, seminit cons_cond failed\n");
        exit(1);
    }

    // producer loop
    for (int i=0;i<numProducers;i++){
        pid_t pid = fork();
        // only forked children will continue
        if (pid==0){
            char name = 'A'+i;
            while (1){
                // start producing and lock mutex
                if (down(prod_cond)==-1){
                    fprintf(stderr, "Error, down prod_cond failed\n");
                    exit(1);
                }
                if (down(mutex)==-1){
                    fprintf(stderr, "Error, down mutex failed\n");
                    exit(1);
                }

                // producer produces an int, updates buffer and next
                int tempVal = *next;
                buffer[*prod]=tempVal;
                *prod=(*prod+1)%bufferSize;
                *next=tempVal+1;

                // print output
                printf("Producer %c Produced: %d\n", name, tempVal);

                // stop producing and unlock mutex
                if (up(mutex)==-1){
                    fprintf(stderr, "Error, up mutex failed\n");
                    exit(1);
                }
                if (up(cons_cond)==-1){
                    fprintf(stderr, "Error, up cons_cond failed\n");
                    exit(1);
                }
            }
            // make sure the child does not continue downwards 
            // outside of its producer loop
            exit(0);
        } else if (pid==-1){
            fprintf(stderr, "Error, fork failed\n");
            exit(1);
        }
    }

    // consumer loop
    for (int i=0;i<numConsumers;i++){
        pid_t pid = fork();
        // only forked children will continue
        if (pid==0){
            char name = 'A'+i;
            while (1){
                // start consuming and lock mutex
                if (down(cons_cond)==-1){
                    fprintf(stderr, "Error, down cons_cond failed\n");
                    exit(1);
                }
                if (down(mutex)==-1){
                    fprintf(stderr, "Error, down mutex failed\n");
                    exit(1);
                }

                // consumer consumes an int, updates buffer
                int tempVal = buffer[*cons];
                *cons = (*cons+1)%bufferSize;

                // print output
                printf("Consumer %c Consumed: %d\n", name, tempVal);

                // stop consuming and unlock mutex
                if (up(mutex)==-1){
                    fprintf(stderr, "Error, up mutex failed\n");
                    exit(1);
                }
                if (up(prod_cond)==-1){
                    fprintf(stderr, "Error, up prod_cond failed\n");
                    exit(1);
                }
            }
            // make sure the child does not continue downwards 
            // outside of its consumer loop
            exit(0);
        } else if (pid==-1){
            fprintf(stderr, "Error, fork failed\n");
            exit(1);
        }
    }

    // make sure parent doesnt exit, allows child processes to continue
    while (1){
        sleep(5);
    }

    return 0;
}