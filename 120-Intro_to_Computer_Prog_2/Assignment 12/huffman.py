'''
File: huffman.py
Author: Arsha Wissinger
Purpose: This file is used to create a tree from the inorder and preorder
traversals of a binary tree. It then takes a binary string used to traverse
the tree and print out the given output from each node, along with the preorder
traversal of the tree.
'''

class Tree:
    '''
    This class is used to create and hold a binary tree.
    self._value is the value of the node, type(int)
    self._left is the value of the left child of the node, type(int or None)
    self._right is the value of the right child of the node, type(int or None)
    '''
    def __init__(self, value):
        '''
        This special method is used to initialize a binary tree
        Parameters: value: the value tied to a node in a tree
        Returns:None
        '''
        self._value = value
        self._left = None
        self._right = None
    
    def value(self):
        '''
        This is a getter method for the node value
        Parameters: None
        Returns: self._value: the node value
        '''
        return self._value
    
    def left(self):
        '''
        This is a getter method for the node's left child
        Parameters: None
        Returns: self._left: the node's left child value
        '''
        return self._left
    
    def right(self):
        '''
        This is a getter method for the node's right child
        Parameters: None
        Returns: self._right: the node's right child value
        '''
        return self._right

    def __str__(self):
        '''
        This special method is used to print the tree as a string
        Parameters: None
        Returns: None
        '''
        if self._value == None:
            return 'None'
        else:
            return '({} {} {})'.format(str(self._value), \
                                      str(self._left), str(self._right))

def print_postorder(tree):
    '''
    This function is used to print the postorder traversal of a tree
    Parameters: tree: the binary tree
    Returns:None
    '''
    if tree == None:
        return 
    else:
        print_postorder(tree.left())
        print_postorder(tree.right())
        print(tree.value(), end=' ')

def print_preorder(tree):
    '''
    This function is used to print the preorder traversal of a tree.
    I made this function to help with testing and debugging.
    Parameters: tree: the binary tree
    Returns:None
    '''
    if tree == None:
        return 
    else:
        print(tree.value(), end=' ')
        print_postorder(tree.left())
        print_postorder(tree.right())

def create_tree(preorder, inorder):
    '''
    This function is used to create a binary tree using the preorder and 
    inorder traversals of a binary tree
    Parameters: preorder: the preorder traversal of a tree
    inorder: the inorder traversal of a tree
    Returns: atree: the newly minted tree
    '''
    if len(preorder) == 0 or len(inorder) == 0:
        return
    tree = Tree(preorder.pop(0))
    index = inorder.index(tree._value)
    tree._left = create_tree(preorder,inorder[:index])
    tree._right = create_tree(preorder,inorder[index+1:])
    return tree

def decode_tree(tree,root_tree,string,ans_list = []):
    '''
    This function is used to decode my binary tree and print out the leaf
    nodes that the binary sequence leads to
    Parameters: tree: the binary tree
    tree1: baseline of the tree
    string: the string used to traverse the tree
    ans_list: the list of values from the tree
    Returns: None
    '''
    if len(string) == 0:
        if tree is None:
            return
        if tree.left() is None and tree.right() is None:
            ans_list.append(tree.value())
    if string == []:
        print()
        print(''.join(ans_list))
        return
    if string == '':
        print()
        print(''.join(ans_list))
        return
    else:
        if int(string[0]) == 0:
            if tree.left() is None and tree.right() is None:
                ans_list.append(str(tree.value()))
                decode_tree(root_tree,root_tree,string, ans_list)
            else:
                decode_tree(tree.left(),root_tree,string[1:], ans_list)
        else:
            if tree.left() is None and tree.right() is None:
                ans_list.append(str(tree.value()))
                decode_tree(root_tree,root_tree,string, ans_list)
            else:
                decode_tree(tree.right(),root_tree,string[1:], ans_list)

# =========================================================
def main():
    '''
    This is my main function used to call my functions and methods above
    using functions such as create_tree and print_postorder
    Parameters:None
    Returns:None
    '''
    line_list = []
    input_ = input('Input file: ')
    fread = open(input_, 'r')
    for line in fread:
        line_list.append(line.strip())
    my_tree = create_tree(line_list[0].split(),line_list[1].split())
    fread.close()
    print_postorder(my_tree)
    decode_tree(my_tree, my_tree,line_list[2],[])
        
if __name__ == '__main__':
    main()
