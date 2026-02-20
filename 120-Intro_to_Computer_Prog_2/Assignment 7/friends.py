'''
File: friends.py
Author: Arsha Wissinger
Purpose: This program is used assemble a linkedlist and a nested 
linkedlist composed of an individuals friends. It will then
print the friends that are shared between the both persons.
'''

from linked_list import *

def main():
    '''
    This is my main function used assemble a linkedlist and a nested 
    linkedlist composed of the individuals friends. It will then
    print the friends that are shared between the both persons.
    Parameters: None
    Returns: None
    '''
    f_name = input('Input file: ')
    f_read = open(f_name, 'r')
    friends = LinkedList()
    for line in f_read:
        clean_line = line.strip().split()
        # initializes person linked list, and friend nodes
        for i in range(len(clean_line)):
            mynode = Node(clean_line[i])
            if friends.in_ll(clean_line[i]) == False:
                friends.add(mynode)
            if i == 0:
                current = friends._head
                while current != None:
                    if current._value == mynode._value:
                        current._friends.add(Node(clean_line[1]))
                    current = current._next
            elif i == 1:
                current = friends._head
                while current != None:
                    if current._value == mynode._value:
                        current._friends.add(Node(clean_line[0]))
                    current = current._next
    # printing out friends in common of name1 and name2
    name1 = input('Name 1: ')
    name2 = input('Name 2: ')
    if friends.name_in_list(name1) == False:
        print("ERROR: Unknown person " + name1)
    elif friends.name_in_list(name2) == False:
        print("ERROR: Unknown person " + name2)
    else:
        if friends.has_common_friends_(name1, name2) == True:
            print('Friends in common:')
            friends.print_friends_(name1, name2)

if __name__ == '__main__':
    main()