/*
* File: sumSquares.c
* Author: Arsha Wissinger
* Purpose: Reads in two positive integers m and n from stdin and prints out
* all the numbers in the interval [m, n]
*/

#include <stdio.h>

/*
* sumSquares(num) -- returns 1 if the number is a sum of squares, 0 otherwise.
* This function assumes the input is greater than 0.
*/
int sumSquares(int num){
    for (int i=1; (i*i)<=num; i++){
        for (int j=i; (j*j)<=num; j++){
            if ((i*i) + (j*j) == num){
                return 1;
            }
        }
    }
    return 0;
}

int main(void){
    int m, n, retVal;
    retVal = scanf("%d %d", &m, &n);
    if (retVal == 0){
        fprintf(stderr, "invalid input\n");
        return 1;
    } else if (m<=0 || n<=0){
        fprintf(stderr, "non-positive or 0 input\n");
        return 1;
    } else if (m>n){
        return 0;
    } else {
        for (int i=m; i<=n; i++){
            if (sumSquares(i)==1){
                printf("%d\n", i);
            }
        }
    }
    return 0;
}