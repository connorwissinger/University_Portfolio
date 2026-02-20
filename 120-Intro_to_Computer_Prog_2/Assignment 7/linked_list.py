'''
File: linked_list.py
Author: Arsha Wissinger
Purpose: This file holds my LinkedList and Node methods that wil be used
within my friends.py file as an import. The function of these classes
are to create a linkedlist and initialize nodes within that linkedlist.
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
    
    def add(self, node):
        '''
        This method adds a node to a linkedlist
        Parameters: node: a node of a linked list
        Returns: None
        '''
        node._next = self._head
        self._head = node

    def has_common_friends(self, name1, name2):
        '''
        This method checks to see if name1 has any friends in common 
        with name2, returns True if there are friends in common and False
        otherwise.
        Parameters: name1: The first name argument (from input)
        name2: The second name argument (from input)
        Returns: True: If there are friends in common
        False: If there are not any friends in common
        '''
        name1_str = ''
        name2_str = ''
        current = self._head
        while current != None:
            if current._value == name1:
                node_curr = current._friends._head
                while node_curr != None:
                    name1_str = str(node_curr._value)
                    if name2_str != '':
                        if name1_str in name2_str:
                            return True
                    node_curr = node_curr._next
            if current._value == name2:
                node_curr = current._friends._head
                while node_curr != None:
                    name2_str = str(node_curr._value)
                    if name1_str != '':
                        if name1_str in name2_str:
                            return True
                    node_curr = node_curr._next
            current = current._next
        return False

    def has_common_friends_(self, name1, name2):
        '''
        This method checks to see if name1 has any friends in common 
        with name2, returns True if there are friends in common and False
        otherwise.
        Parameters: name1: The first name argument (from input)
        name2: The second name argument (from input)
        Returns: True: If there are friends in common
        False: If there are not any friends in common
        '''
        name1_ = []
        name2_ = []
        current = self._head
        while current != None:
            if current._value == name1:
                node_curr = current._friends._head
                while node_curr != None:
                    name1_str = str(node_curr._value)
                    name1_.append(name1_str)
                    node_curr = node_curr._next
            if current._value == name2:
                node_curr = current._friends._head
                while node_curr != None:
                    name2_str = str(node_curr._value)
                    name2_.append(name2_str)
                    node_curr = node_curr._next
            current = current._next
        if len(name1_)>=len(name2_):
            for i in range(len(name1_)):
                if name1_[i] in name2_:
                    return True
        if len(name1_)<len(name2_):
            for i in range(len(name2_)):
                if name2_[i] in name1_:
                    return True

    def print_friends(self, name1, name2):
        '''
        This method prints all of the friends that name1 and name2 have in
        common.
        Parameters: name1: The first name argument (from input)
        name2: The second name argument (from input)
        Returns: None
        '''
        name1_str = ''
        name2_str = ''
        current = self._head
        while current != None:
            if current._value == name1:
                node_curr = current._friends._head
                while node_curr != None:
                    name1_str = str(node_curr._value)
                    if name2_str != '':
                        if name1_str == name2_str:
                            print(name1_str)
                    node_curr = node_curr._next
            if current._value == name2:
                node_curr = current._friends._head
                while node_curr != None:
                    name2_str = str(node_curr._value)
                    if name1_str != '':
                        if name1_str == name2_str:
                            print(name1_str)
                    node_curr = node_curr._next
            current = current._next

    def print_friends_(self, name1, name2):
        '''
        This method prints all of the friends that name1 and name2 have in
        common.
        Parameters: name1: The first name argument (from input)
        name2: The second name argument (from input)
        Returns: None
        '''
        name1_ = []
        name2_ = []
        current = self._head
        while current != None:
            if current._value == name1:
                node_curr = current._friends._head
                while node_curr != None:
                    name1_str = str(node_curr._value)
                    name1_.append(name1_str)
                    node_curr = node_curr._next
            if current._value == name2:
                node_curr = current._friends._head
                while node_curr != None:
                    name2_str = str(node_curr._value)
                    name2_.append(name2_str)
                    node_curr = node_curr._next
            current = current._next
        name1_.sort()
        name2_.sort()
        if len(name1_)>=len(name2_):
            for i in range(len(name1_)):
                if name1_[i] in name2_:
                    print(name1_[i])
        if len(name1_)<len(name2_):
            for i in range(len(name2_)):
                if name2_[i] in name1_:
                    print(name2_[i])


    def in_ll(self, node):
        '''
        This method checks to see if a node is within a linkedlist
        Parameters: node: a node of a linked list
        Returns: True: if the node is within the linkedlist
        False: if the node is not within the linkedlist
        '''
        current = self._head
        while current != None:
            if node == current._value:
                return True
            current = current._next
        return False

    def name_in_list(self, name):
        '''
        This method checks to see if a name is within a linkedlist
        Parameters: node: a node of a linked list
        Returns: True: if the name is within the linkedlist
        False: if the name is not within the linkedlist
        '''
        current = self._head
        while current != None:
            if name == current._value:
                return True
            current = current._next
        return False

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
        self._friends = LinkedList()
    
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
    
    def friends(self):
        '''
        This method returns the friend value of a node
        Parameters: None
        Returns: self._friends: the friend value of a node
        '''
        return self._friends

    def next(self):
        '''
        This method returns the next node in a linked list
        Parameters: None
        Returns: self._next: the next value in a linkedlist
        '''
        return self._next