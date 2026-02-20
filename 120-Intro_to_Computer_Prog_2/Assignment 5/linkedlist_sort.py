'''
File: linkedlist_sort.py
Author: Arsha Wissinger
Purpose: The purpose of this doccument is to create a linkedlist, with 
methods sort, which is used to sort a linked list, and insert, to help
insert the node into the position we require for our linkedlist.
'''

class LinkedList:
    '''
    This class is used to make a linked list, sort a linked list, and lastly
    add and remove from a linked list
    '''
    def __init__(self):
        '''
        This method initializes a linkedlist
        Parameters: None
        Returns: None
        '''
        self._head = None
    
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
            elif current._value > newll._head._value:
                newll.add(current)
            else:
                while curr_node != None:
                    if int(current._value) >= int(curr_node._value):
                        newll.insert(curr_node,current)
                        break
                    elif int(current._value) < int(curr_node._value):
                        newll.insert(curr_node,current)
                        break
        self._head = newll._head
    
    def add(self, node):
        '''
        This method sorts the nodes of a linkedlist
        Parameters: node: a node of a linked list
        Returns: None
        '''
        node._next = self._head
        self._head = node
        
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
    
    def insert(self, node1, node2):
        '''
        This method inserts node2 after node1
        Parameters: node1: the first node, node2: the second node
        Returns: None
        '''
        assert node1 != None
        node2._next = node1._next
        node1._next = node2
    
    def __str__(self):
        '''
        This method sorts the nodes of a linkedlist
        Parameters: None
        Returns: string: a string representation of the linkedlist
        '''
        string = 'List[ '
        curr_node = self._head
        while curr_node != None:
            string += str(curr_node)
            curr_node = curr_node.next()
        string += ']'
        return string

class Node:
    '''
    This class is used to initialize a node and return information
    surrounding that node such as its value and what comes after it.
    '''
    def __init__(self, value):
        '''
        This method initializes a node for a linked list
        Parameters: value: the value of a node
        Returns: None
        '''
        self._value = value
        self._next = None
    
    def __str__(self):
        '''
        This method returns a string representation of a node
        Parameters: None
        Returns: str(self._value) + "; ": string representation of a node
        '''
        return str(self._value) + "; "
        
    
    def value(self):
        '''
        This method returns the value of a node
        Parameters: None
        Returns: self._value: the value of a node
        '''
        return self._value
    
    def next(self):
        '''
        This method initializes a node for a linked list
        Parameters: None
        Returns: self._next: the next value in a linkedlist
        '''
        return self._next

# =========================================================
def main():
    '''
    This is my main function used to call my class definitions and 
    functions written above. This is creating a linkedlist
    and populating it with the values from the input file.
    Parameters: 
    None
    Returns: 
    None
    '''
    myll = LinkedList()
    finput= input()
    fread = open(finput,'r')
    
    aline = fread.readline()
    sline = aline.strip().split()
    if sline == []:
        print(myll)
        return
    for input_ in sline:
        myll.add(Node(input_))
    myll.sort()
    print(myll)

if __name__ == '__main__':
    main()
