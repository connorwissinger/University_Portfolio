'''
File: writer_bot_ht.py
Author: Arsha Wissinger
Purpose: The purpose of this program is to read an input text file
and create a markov chain algorithm of the words within the text to
attempt writing coherent english. 
'''

import random
random.seed(8)
import sys

class Hashtable:
    '''
    This class is designed to create a hashtable object using
    argument size designating the size of the hashtable.
    self._pairs: the hashtable, type(list)
    self._size: the size of the hashtable, type(integer)
    '''
    def __init__(self, size):
        '''
        This method is used to initialize the values of the Hashtable
        Parameters: size: the size of the hashtable
        Returns: None
        '''
        self._pairs = [None] * size
        self._size = size

    def _hash(self, key):
        '''
        This method is used to create my hash id for the values
        entering my hashtable
        Parameters: key: the key to be hashed
        Returns: p % self._size: the hash id
        '''
        p = 0
        for c in key:
            p = 31*p + ord(c)
        return p % self._size

    def put(self, key, value):
        '''
        This method is used to add an object to the hashtable,
        assumes that the object is not already within the table
        Parameters: key: the key of the corresponding value
        value: the value of the corresponding key
        Returns: None
        '''
        i = self._hash(key)
        if self._pairs[i] != None:
            while True:
                i -= 1
                if i < 0:
                    i = len(self._pairs) - 1
                if self._pairs[i] == None:
                    break
        self._pairs[i] = [key,[value]]

    def append(self, key, value):
        '''
        This method is used to append items to the list of values
        if the value is already within the hashtable.
        Parameters: key: the key of the item
        value: the value of the item
        Returns: None
        '''
        index = self.find(key)
        self._pairs[index][1].append(value)

    def get(self, key):
        '''
        This method is used to return the key value pair for a given
        key.
        Parameters: key: the key of the item
        Returns: self._pairs[self._hash(key)][1]: the key value pair
        at that index
        '''
        return self._pairs[self._hash(key)][1]
    
    def find(self, key):
        '''
        This method is used to find the index location within the hashtable
        of a key.
        Parameters: key: the key of the item
        Returns: i: hash id for a given key
        '''
        if self._pairs[self._hash(key)] != None and \
            key == self._pairs[self._hash(key)][0]:
            return self._hash(key)
        else:
            for i in range(len(self._pairs)):
                if self._pairs[i] != None:
                    if key == self._pairs[i][0]:
                        return i

    def __contains__(self, key):
        '''
        This method is used to check if a value is within my hashtable,
        if it is, method returns True, and otherwise returns False.
        Parameters: key: the key of the item
        Returns: True: if the key is present, False: if the key is absent
        '''
        if self._pairs[self._hash(key)] != None and \
            key == self._pairs[self._hash(key)][0]:
            return True
        else:
            for i in range(len(self._pairs)):
                if self._pairs[i] != None:
                    if key == self._pairs[i][0]:
                        return True
        return False

    def __str__(self):
        '''
        This method is used to print out a string representation
        of an object.
        Parameters: None
        Returns: str(self._pairs): the hashtable printed as a string
        '''
        return str(self._pairs)

def create_wordlist(fname, table):
    '''
    This function is used to fill the HashTable with the key value pairs
    of the prefixes mapped to their respective suffixes.
    Parameters: fname: the name of the file, table: the hashtable
    Returns: None
    '''
    fread = open(fname, 'r')
    NONWORD = '@'
    last1 = NONWORD
    last2 = NONWORD
    w1 = None
    w2 = None
    for line in fread:
        sline = line.split()
        if sline != []:
            if len(sline) == 1:
                w1=sline[0]
                w2=last2
            else:
                w1 = sline[0]
                w2 = sline[1]
            for i in range(len(sline)):  # iterating through line
                if table.__contains__(str(last1+' '+last2)) == False:
                    table.put(str(last1+' '+last2),w1)
                else:
                    table.append(str(last1+' '+last2),w1)
                last1 = last2
                last2 = w1
                w1 = w2
                if i >= len(sline)-2:
                    w2 = sline[-1]
                else:
                    w2 = sline[i+2]

def writer_bot(table):
    '''
    This function is used to take the hashtable and write text using
    the markov chain algorithm. It takes the words and appends them to
    a list to be printed.
    Parameters: table: the hashtable
    Returns: word_list: the final list of words to be printed
    '''
    NONWORD = '@'
    w1 = NONWORD
    w2 = NONWORD
    pre = str(w1+' '+w2)
    word_list = []
    while table.__contains__(pre):
        index = table.find(pre)
        if len(table._pairs[index][1]) > 1:
            length = len(table._pairs[index][1])
            ran_num = random.randint(0,length-1)
            w3 = table._pairs[index][1][ran_num]
            word_list.append(w3)
            w1 = w2
            w2 = w3
            pre = str(w1+' '+w2)
        else:
            w3 = table._pairs[index][1][0]
            word_list.append(w3)
            w1 = w2
            w2 = w3
            pre = str(w1+' '+w2)
    return word_list

def print_wordlist(word_list, word_count):
    '''
    This function is used to take the final list of words and print
    the correct ammount of words per line including the final line.
    Parameters: word_list: the list of words, word_count: the count
    of words to be printed
    Returns: None
    '''
    for i in range(0,word_count,10):
        if i+10>word_count:
            print(' '.join(word_list[i:word_count]))
        else:
            print(' '.join(word_list[i:i+10]))        

# =========================================================
def main():
    '''
    This is my main function used to call my functions and methods above.
    This initializes a hashtable, recieves inputs regarding the size of the
    table, the ammount of words to be printed, and the prefix size, which then
    generates the words and prints them.
    Parameters: None
    Returns: None
    '''
    fname = input()
    hash_size = input()
    prefix_s = input()
    num_words = input()
    if int(prefix_s) < 1:
        print("ERROR: specified prefix size is less than one")
        sys.exit(0)
    if int(num_words) < 1:
        print("ERROR: specified size of the generated text is less than one")
        sys.exit(0)
    h_table = Hashtable(int(hash_size))
    create_wordlist(fname, h_table)
    print_wordlist(writer_bot(h_table), int(num_words))

if __name__ == '__main__':
    main()
