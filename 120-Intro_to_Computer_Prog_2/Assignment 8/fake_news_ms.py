'''
File: fake_news_ms.py
Author: Arsha Wissinger
Purpose: The purpose of this file is to sort a python list using
merge-sorting. If more than one word has the same count, the words
will be printed in alphabetical order.
'''

import sys
import string

class Word:
    '''
    This class is used to initialize and create word objects for
    a class that will hold the words count as well.
    '''
    def __init__(self, word):
        '''
        initializes word and its count
        '''
        self._word = word
        self._count = 1

    def word(self):
        return self._word
    
    def count(self):
        return self._count
    
    def incr(self):
        '''
        increments word's count
        '''
        self._count += 1
    
    def __lt__(self, other):
        '''
        shows if one object has a greater count than the other
        '''
        return self._count < other._count

    def __str__(self):
        '''
        string representation of the object
        '''
        return str(self._word) + str(self._count)

def r_file():
    '''
    This function takes a filename input and creates an organized
    and cleaned list of words from the file input.
    Parameters: None
    Returns: cleaned_list: The list of cleaned words
    '''
    fname = input('File: ')
    fread = open(fname, 'r')
    cleaned_list = []
    for line in fread:
        if line[0] != '#':
            comma_split = line.split(',')
            space_split = comma_split[4].split()
            # splitting with multiple for loops to iterate 
            # through every split value
            for i in range(len(space_split)):
                strip_punc = space_split[i].strip(string.punctuation)
                clean_word = strip_punc.lower().split("'")
                for j in range(len(clean_word)):
                    per_split = clean_word[j].split('.')
                    for h in range(len(per_split)):
                        dash_split = per_split[h].split('-')
                        for k in range(len(dash_split)):
                            if len(dash_split[k]) > 2:
                                cleaned_list.append(dash_split[k])
    return sorted(cleaned_list)

def store_data(fname):
    '''
    This function is used to take and sort the data from the input
    file into a list of words used. 
    Parameters: Fname: the file name
    Returns: Final_List, the list of final words.
    '''
    word_obj = []
    for i in range(len(fname)):
        # nested for loop iterates through class objects
        for j in range(len(word_obj)):
            if fname[i] == word_obj[j]._word:
                word_obj[j].incr()
        if fname[i] not in word_obj:
            words = Word(fname[i])
            word_obj.append(words)
    final_list = []
    a = 0
    for i in range(len(word_obj)):
        for j in range(len(final_list)):
            if final_list[j]._word == word_obj[i]._word:
                a = 1
            else:
                a = 0
        if a == 0:
            final_list.append(word_obj[i])
    return final_list

def merge_sort(left, right, merge = []):
    '''
    This is my mergesort function used to mergesort a list
    based off the object count
    Parameters: left: the left side of the list
    right: the right side of the list
    merge: the newly made mergelist
    Returns: the recursive function calls and finally the merge list
    '''
    if left == [] and right == []:
        return merge
    if left == [] and right != []:
        merge.append(right[0])
        return merge_sort(left,right[1:],merge)
    if right == [] and left != []:
        merge.append(left[0])
        return merge_sort(left[1:],right,merge)
    if left[0]._count > right[0]._count:
        merge.append(left[0])
        return merge_sort(left[1:],right,merge)
    if left[0]._count == right[0]._count:
        merge.append(left[0])
        return merge_sort(left[1:],right,merge)
    else:
        merge.append(right[0])
        return merge_sort(left,right[1:],merge)

# =========================================================
def main():
    '''
    This is my main function used to call my class and methods above.
    This will take a file and return the most used words.
    Parameters: None
    Returns: None
    '''

    sys.setrecursionlimit(4000)
    word_list = store_data(r_file())
    sort_len = len(word_list)//2
    sorted = merge_sort(word_list[:sort_len],word_list[sort_len:], [])
    num_ = input('N: ')
    for i in range(len(sorted)):
        if int(num_) == i:
            words_above = sorted[i]._count
    for i in range(len(sorted)):
        if sorted[i]._count >= words_above:
            print(str(sorted[i]._word), ':', str(sorted[i]._count))
  
if __name__ == '__main__':
    main()