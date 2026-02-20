'''
File: word_grid.py
Author: Arsha Wissinger
Date: 8/28/23
Class: CSC 120

Description:
This is my work for Assignment 1, word grid.
'''

import random

def init():
    '''
    This function takes two inputs for grid size and seed value 
    and initializes
    the values to be used in the following functions.
    
    Parameters:
    grid_size: the size of the grid
    seed_value: the random number seed
    
    Returns: None
    '''
    grid_size = int(input())
    seed_value = input()
    random.seed(seed_value)
    return grid_size
    
def make_grid(grid_size):
    '''
    This function creates and returns a grid of elements
    
    Parameters:
    grid_size: the size of the grid
    
    Returns:
    grid_list: this is the newly formed grid with dimensions 
    grid_size x grid_size
    '''
    letters = 'abcdefghijklmnopqrstuvwxyz'
    grid_list = []
    for i in range(grid_size):
        new_list = []
        grid_list.append(new_list)
        for j in range(grid_size):
            grid_list[i].append(random.choice(letters))
    return grid_list
    
def print_grid(grid):
    '''
    This function takes a grid and prints the lists out one row 
    at a time
    
    Parameters:
    grid: the grid argument given from make_grid function
    
    Returns: None
    '''
    for i in range(len(grid)):
        a = ', '.join(grid[i])
        print(a)

def main():
    '''
    This function is used to call the 3 functions written to make and 
    print out
    a word grid.
    '''
    grid_size = init()
    grid_list = make_grid(grid_size)
    print_grid(grid_list)
    

if __name__ == '__main__':
    main()
