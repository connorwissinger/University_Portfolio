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

    def add_left(self, value):
        '''
        This method is used to add a node to the left child of a tree
        Parameters: value: the value for the node
        Returns: None
        '''
        if self._left == None:
            self._left = Tree(value)
        else:
            self._left.add_left(value)

    def add_right(self, value):
        '''
        This method is used to add a node to the right child of a tree
        Parameters: value: the value for the node
        Returns: None
        '''
        if self._right == None:
            self._right = Tree(value)
        else:
            self._right.add_right(value)   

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

def find(preorder, inorder):
    '''
    This function is used to find the indexing location of the root node
    in the inorder traversal.
    Parameters: preorder: the preorder traversal of a tree
    inorder: the inorder traversal of a tree
    Returns: i: the indexing location of the root node in the inorder traversal
    '''
    value = preorder[0]
    for i in range(len(inorder)):
        if inorder[i] == value:
            return i
        
def find_inorder(inorder,value):
    '''
    This function is used to find the indexing location of any node in the
    inorder traversal of a tree.
    Parameters: value: the value of the node we are looking for
    inorder: the inorder traversal of a tree
    Returns: i: the indexing location of the node in inorder traversal
    '''
    for i in range(len(inorder)):
        if inorder[i] == value:
            return i

def create_tree(preorder, inorder):
    '''
    This function is used to create a binary tree using the preorder and 
    inorder traversals of a binary tree
    Parameters: preorder: the preorder traversal of a tree
    inorder: the inorder traversal of a tree
    Returns: atree: the newly minted tree
    '''
    node_start = find(preorder, inorder)
    left = inorder[:node_start]
    right = inorder[node_start+1:]
    atree = Tree(preorder[0])
    for i in range(len(preorder)):
        if preorder[i] in left:
            if i < find_inorder(inorder, preorder[i]):
                atree.add_left(preorder[i])
            else:
                atree.add_left(preorder[i])
        if preorder[i] in right:
            if i < find_inorder(inorder, preorder[i]):
                atree.add_right(preorder[i])
            else:
                atree.add_right(preorder[i])
    return atree

def decode_tree(tree, tree1,string, ans_list = []):
    '''
    This function is used to decode my binary tree and print out the leaf
    nodes that the binary sequence leads to
    Parameters: tree: the binary tree
    tree1: baseline of the tree
    string: the string used to traverse the tree
    ans_list: the list of values from the tree
    Returns: None
    '''
    if string == []:
        print()
        print(''.join(ans_list))
        return
    if string == '':
        print()
        print(''.join(ans_list))
        return
    else:
        if string[0] == str(0):
            if tree.left() is None:
                ans_list.append(str(tree.value()))
                decode_tree(tree1, tree1,string[1:], ans_list)
            else:
                decode_tree(tree.left(), tree1,string[1:], ans_list)
        else:
            if tree.right() is None:
                ans_list.append(str(tree.value()))
                decode_tree(tree1, tree1,string[1:], ans_list)
            else:
                decode_tree(tree.right(), tree1,string[1:], ans_list)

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
    print_postorder(my_tree)
    decode_tree(my_tree, my_tree,line_list[2], [])
    
        



if __name__ == '__main__':
    main()
