/*
* File: median.c
* Author: Arsha Wissinger
* Purpose: Calulates the median of a list of numbers. Takes inputs from
* stdin with the first being the number of ints to read in, followed by ints.
*/

#include <stdio.h>
#include <stdlib.h>

/*
* bubbleSort(*intArr, size) -- uses bubblesort algorithm to sort int list
*/
int *bubbleSort(int *intArr, int size){
    for (int i=0;i<size;i++){
        for (int j=0;j<size-i-1;j++){
            if (intArr[j]>intArr[j+1]){
                int temp = intArr[j+1];
                intArr[j+1] = intArr[j];
                intArr[j] = temp;
            }
        }
    }
    return intArr;
}

/*
* printMed(*intArr, size) -- prints the median of an integer list
*/
float printMed(int *intArr, int size){
    float median;
    if (size%2==0){
        int first = intArr[size/2];
        int second = intArr[(size/2)-1];
        median = ((float)first+second)/2;
    } else {
        median = intArr[(size/2)];
    }
    printf("%.1f\n", median);
    return median;
}

int main(void){
    int retVal, numNums, num;
    retVal = scanf("%d", &numNums);
    if (numNums < 1){
        fprintf(stderr, "Invalid numeric input\n");
        return 1;
    }
    if (retVal==-1){
        fprintf(stderr, "N integers were not read\n");
        return 1;
    }
    int *nums = calloc(numNums, sizeof(int));
    if (nums == NULL){
        fprintf(stderr, "Out of memory!\n");
        return 1;
    }
    int z = 0;
    while (retVal > 0 && z<numNums){
        retVal = scanf("%d", &num);
        if (retVal == 1){
            nums[z] = num;
            z++;
        }
    }
    nums = bubbleSort(nums, z);
    printMed(nums, z);
    if (z!=numNums){
        fprintf(stderr, "N integers were not read\n");
        return 1;
    }
    if (retVal==-1){
        return 0;
    } else {
        return 1;
    }
}