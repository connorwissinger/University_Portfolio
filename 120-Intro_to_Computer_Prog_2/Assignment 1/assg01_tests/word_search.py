'''
File: word_grid.py
Author: Arsha Wissinger
Date: 8/28/23
Class: CSC 120

Description:
This is my work for Assignment 1, word search.
'''

def concat_elements2(slist, startpos, stoppos):
    '''
    This function takes a elements from a list and slices 
    it from the startpos to stoppos, and returns a new 
    string of the joined elements.
    
    Parameters:
    slist: the list of elements used
    startpos: the starting position for list slicing
    stoppos: the end position for list slicing
    
    Returns:
    ''.join(a): This is the properly formatted version of 
    the joined list's elements
    '''
    if startpos < 0 and stoppos > len(slist):
        return ''.join(slist)
    if startpos < 0:
        startpos = 0
    if stoppos > len(slist):
        stoppos = -1
    if startpos == stoppos:
        return slist[startpos]
    if startpos > stoppos:
        return ''
    a = slist[int(startpos):int(stoppos+1)]
    b = ''.join(''.join(i) for i in a)
    return b

def column2list(grid, n):
    '''
    This function takes a grid and a index value to take 
    the column of a grid and format a new list of values 
    from the column.
    
    Parameters:
    grid: the grid of elements
    n: index variable to choose column
    
    Returns: 
    list: the new list formed from the grid of column n
    '''
    list = []
    for i in range(len(grid)):
        list.append(grid[i][n])
    return list

def m_grid():
    a = input()
    open_f = open(a,'r')
    grid = []
    for i in open_f:
        b = i.split()
        grid.append(b)
    return grid

def w_list():
    a = input()
    open_b = open(a,'r')
    word_list = []
    for i in open_b:
        word_list.append(i[:-1])
    return word_list
        

def occurs_in(grid, word_list):
    '''
    This function takes a string and cross checks the string 
    with the words from word_list to see if substr is in 
    word_list, and if so is printed.
    
    Parameters:
    substr: the string that is being checked if within word_list
    word_list: the list of legal words

    Returns: None
    '''
    new_grid = []
    legal_words = []
    v = []
    for i in range(len(grid)):
        f = grid[i]
        for j in range(len(grid)):
            for k in range(len(word_list)):
                print(concat_elements2(f, 0, len(f)))
                if word_list[k] in concat_elements2(f, 0, len(f)):
                    if word_list[k] in legal_words:
                        continue
                    else:
                        legal_words.append(word_list[k])
    
    for i in range(len(grid)):
        g = f[::-1]
        for j in range(len(grid)):
            for k in range(len(word_list)):
                if word_list[k] in concat_elements2(g, 0, len(g)):
                    if word_list[k] in legal_words:
                        continue
                    else:
                        legal_words.append(word_list[k])

    for i in range(len(grid)):
        new_grid.append(column2list(grid, i))
    
    for i in range(len(grid)):
        v_grid = new_grid[i]
        for j in range(len(grid)):
            for k in range(len(word_list)):
                if word_list[k] in concat_elements2(v_grid, 0, len(v_grid)):
                    if word_list[k] in legal_words:
                        continue
                    else:
                        legal_words.append(word_list[k])

    for i in range(len(grid)):
        h = v_grid[::-1]
        for j in range(len(grid)):
            for k in range(len(word_list)):
                if word_list[k] in concat_elements2(h, 0, len(h)):
                    if word_list[k] in legal_words:
                        continue
                    else:
                        legal_words.append(word_list[k])

    for i in range(len(grid)):
        for j in range(len(grid)-i):
            v.append(grid[j][j+i])
        for j in range(len(grid)-i-1):
            v.append(grid[j+1+i][j+i])
        
    for i in range(len(grid)):
        for j in range(len(grid)):
            for k in range(len(word_list)):
                if word_list[k] in concat_elements2(v, 0, len(v)):
                    if word_list[k] in legal_words:
                        continue
                    else:
                        legal_words.append(word_list[k])

    legal_words.sort()
    for i in range(len(legal_words)):
        print(legal_words[i])

xyz = w_list()        
abc = m_grid()
occurs_in(abc,xyz)