'''
File: fake_news.py
Author: Arsha Wissinger
Purpose: The purpose of this file is to read news headlines
and take the words and sort them into a linkedlist with their
value being how often the word was recieved, and returns the words that
were more common than n'th (second input) node.
'''

import string

class Node:
    '''
    This class is used to modify a create a linkedlist using nodes.
    '''
    def __init__(self, word):
        '''
        This method initializes instance values, self._word,
        self._count, and self._next
        Parameters: word: the word value of a node
        Returns: None
        '''
        self._word = word
        self._count = 1
        self._next = None

    def word(self):
        return self._word
    
    def count(self):
        return self._count
    
    def next(self):
        return self._next
    
    def set_next(self, target):
        '''
        This method changes the next element in a linkedlist
        Parameters: targer: the next node to be placed in
        Returns: None
        '''
        self._next = target

    def incr(self):
        '''
        This method increases count by 1 when called
        Parameters: None
        Returns: None
        '''
        self._count += 1

    def __str__(self):
        '''
        This method prints a string representation of a linkedlist
        Parameters: None
        Returns: None
        '''
        return self._word, self._count, self._next
    
class LinkedList:
    '''
    This class is used to modify a linkedlist, using methods sort, add
    remove and so forth.
    '''
    def __init__(self):
        '''
        This method initializes  instance value self._head
        Parameters: None
        Returns: None
        '''
        self._head = None

    def is_empty(self):
        '''
        This method checks if the linkedlist is empty
        Parameters: None
        Returns: True: if the list is empty, False: if the list is not empty
        '''
        if self._head == None:
            return False
        else:
            return True
    
    def head(self):
        return self._head
    
    def update_count(self, word):
        '''
        This method increments the count of a nodes ._count attribute
        Parameters: word: the word value of a node
        Returns: None
        '''
        current = self._head
        while current != None:
            if word == current._head:
                current._count += 1
            elif word != current._head:
                new_node = Node(word)
            current = current._next

    def rm_from_hdm(self):
        '''
        This method removes the first value of a linkedlist
        Parameters: None
        Returns: None
        '''
        self._head = self._next

    # source: Assignment 5
    def insert(self, node1, node2):
        '''
        This method inserts node2 after node1
        Parameters: node1: the first node, node2: the second node
        Returns: None
        '''
        assert node1 != None
        node2._next = node1._next
        node1._next = node2

    # source: Assignment 5
    def remove(self):
        '''
        This method removes a node from the head of the list and return
        the node that was moved
        Parameters: None
        Returns: _node: the node of a list to be removed
        '''
        assert self._head != None
        _node = self._head
        self._head = _node._next
        _node._next = None
        return _node

    # source: Assignment 5
    def sort(self):
        '''
        This method sorts the nodes of a linkedlist
        Parameters: None
        Returns: None
        '''
        to_be_sorted = self._head
        newll = LinkedList()
        while to_be_sorted != None:
            to_be_sorted = to_be_sorted._next
            current = self.remove()
            curr_node = newll._head
            if newll._head == None:
                newll.add(current)
            elif current._count > newll._head._count:
                newll.add(current)
            else:
                while curr_node != None:
                    if int(current._count) >= int(curr_node._count):
                        newll.insert(curr_node,current)
                        break
                    elif int(current._count) < int(curr_node._count):
                        newll.insert(curr_node,current)
                        break
        self._head = newll._head

    # source: Assignment 5
    def add(self, node):
        '''
        This method adds a value at the start of a linkedlist
        Parameters: node: a node in the linkedlist
        Returns: None
        '''
        node._next = self._head
        self._head = node

    def get_nth_highest_count(self, n):
        '''
        This method finds the value at n'th highest count
        Parameters: n: an integer representing n'th node
        Returns: current._count: the count of the n'th node
        '''
        current = self._head
        count = 0
        while current != None:
            if count == n:
                return current._count
            count += 1
            current = current._next
    
    def print_up_to_count(self, n):
        '''
        This method prints all words with count values up to n
        Parameters: n: an integer representing n'th node
        Returns: None
        '''
        current = self._head
        while current != None:
            if current._count >= int(n):
                print("{} : {:d}".format(current._word, current._count))
            current = current._next
    
    def __str__(self):
        '''
        This method prints a string representation of a linkedlist
        Parameters: None
        Returns: None
        '''
        curr_node = self._head
        while curr_node != None:
            print(curr_node._word, curr_node._count)
            curr_node = curr_node.next()

def r_file():
    '''
    This function takes a filename input and creates an organized
    and cleaned list of words from the file input.
    Parameters: None
    Returns: cleaned_list: The list of cleaned words
    '''
    fname = input()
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
    return cleaned_list

def create_ll(cleaned_list):
    '''
    This function takes a list of words, and creates a linkedlist,
    and then procedes to sort the linkedlist, and print out words
    used more than k_value times.
    Parameters: cleaned_list: a list of cleaned words
    Returns: None
    '''
    myll = LinkedList()
    count_list = []                        
    for i in range(len(cleaned_list)):
        if cleaned_list[i] in count_list:
            current = myll._head
            while current != None:
                if cleaned_list[i] == current._word:
                    current.incr()
                current = current._next
        elif cleaned_list[i] not in count_list:
            myll.add(Node(cleaned_list[i]))
            count_list.append(cleaned_list[i])
    # sorting my linkedlist and printing values up to k
    myll.sort()
    num_count = input()
    h_count = myll.get_nth_highest_count(num_count)
    mydict = {}
    current = myll._head
    while current != None:
        mydict[current._word] = current._count
        current = current._next
    if int(num_count) == 0:
        num = max(sorted(mydict.values()))
    elif int(num_count) == 1:
        num = 1
    else:
        num = sorted(mydict.values())[(-(int(num_count)+1))]
    for key in mydict:
        if mydict[key] == num:
            k_value = int(mydict[key])
    myll.print_up_to_count(k_value)

# =========================================================
def main():
    '''
    This is my main function used to call my class methods used above.
    This function will call my read file and create linkedlist functions.
    Parameters: None
    Returns: None
    '''
    word_ = r_file()
    create_ll(word_)
    
if __name__ == '__main__':
    main()