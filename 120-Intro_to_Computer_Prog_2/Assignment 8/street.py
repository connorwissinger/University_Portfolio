'''
File: street.py
Author: Arsha Wissinger
Purpose: The purpose of this program is to take a string holding
parameters for some number of parks, buildings, and empty lots. It will
take these parameters and cohesively print icon depictions of them.
'''

class Building:
    '''
    This class is used to create and define a Building object.
    __init__ method initializes the building and its attributes
    at_height method prints a string representation at height, height
    '''
    def __init__(self, width, height, character):
        '''
        This function is used to initialize a Building with values width 
        height, and character. 
        self._width is the width of the building
        self._height is the height of the building
        self._character is the character used
        returns: None
        '''
        self._width = width
        self._height = height
        self._character = character

    def at_height(self, height):
        '''
        This function is used to return a string representation of a Building
        at height, height.
        Parameters: height: the string representating an building at height, 
        height
        Returns: ' '*int(self._width): this is a string representation of a 
        building at height, height
        '''
        if int(height) >= int(self._height):
            return ' '*int(self._width)
        else:
            return self._character*int(self._width)

class Park:
    '''
    This class is used to create and define a Park object.
    __init__ method initializes the Park and its attributes
    at_height method prints a string representation at height, height
    '''
    def __init__(self, width, character):
        '''
        This function is used to initialize a Park with values width 
        and character. 
        self._width is the width of the park
        self._character is the character used
        returns: None
        '''
        self._width = width
        self._character = character

    def at_height(self, height):
        '''
        This function is used to return a string representation of a Park
        at height, height.
        Parameters: height: the string representating an Park at height, 
        height
        Returns: (' '*(int(self._width)//2))+'|'+(' '*(int(self._width)//2)):
        this is a string representation of a park at height, height
        '''
        if height == 0:
            return (' '*(int(self._width)//2))+'|'+(' '*(int(self._width)//2))
        if height == 1:
            return (' '*(int(self._width)//2))+'|'+(' '*(int(self._width)//2))
        if height == 2:
            return (' '*(int(self._width)//2-2))+(self._character*5)+\
            (' '*((int(self._width)//2)-2))
        if height == 3:
            return (' '*(int(self._width)//2-1))+(self._character*3)+\
            (' '*((int(self._width)//2)-1))
        if height == 4:
            return (' '*(int(self._width)//2))+self._character+\
            (' '*(int(self._width)//2))
        if height >= 5:
            return ' '*int(self._width)

class EmptyLot:
    '''
    This class is used to create and define an EmptyLot object.
    __init__ method initializes the emptylot and its attributes
    at_height method prints a string representation at height, height
    '''
    def __init__(self, width, character):
        '''
        This function is used to initialize an EmptyLot with values
        width and character. 
        self._width is the width of the lot,
        self._character is the character used
        self._new_character is the string with underscores replaced 
        with whitespace.
        returns: None
        '''
        self._width = width
        self._character = character
        self._new_character = character.replace('_',' ')

    def at_height(self, height):
        '''
        This function is used to return a string representation of an empty lot
        at height, height.
        Parameters: height: the string representating an emptylot at height, 
        height
        Returns: self._new_character*div+self._new_character[0]:
        this is a string representation of an empty lot at height, height
        '''
        remainder = int(self._width) % len(self._new_character)
        div = int(self._width) // len(self._new_character)
        if height == 0:
            if int(self._width) % len(self._new_character) != 0:
                if remainder == 1:
                    return self._new_character*div+self._new_character[0]
                if remainder == 2:
                    return self._new_character*div+self._new_character[0]+\
                    self._new_character[1]
                if remainder == 3:
                    return self._new_character*div+self._new_character[0]+\
                    self._new_character[1]+self._new_character[2]
            else:
                return self._new_character * int(div)
        else:
            return ' '*int(self._width)

def find_height(list, max_h=0):
    '''
    This function is used to find the maximum height of the buildings and 
    objects in the picture product.
    Parameters: list: the split_input list from main
    max_h = 0: this is my max height value
    Returns: find_height(list[1:], max_h): the recursive call on the
    function
    '''
    if len(list) == 0:
        return max_h
    else:
        if 'b' in list[0]:
            split_1 = list[0].split(':', 1)
            split_2 = split_1[1].split(',')
            if int(split_2[1]) > max_h:
                max_h = int(split_2[1])
                return find_height(list[1:], max_h)
        if 'p' in list[0]:
            if int(max_h) < 5:
                max_h = 5
            return find_height(list[1:], max_h)
        if 'e' in list[0]:
            if int(max_h) < 1:
                max_h = 1
        return find_height(list[1:], max_h)

def print_street_at_height(height, list, combined_str = ''):
    '''
    This function is used to print the street at the argument, height
    which comes as an integer value. It will then return the string
    of the picture at height, height.
    Parameters: height: height of the picture product
    list: the split_input list from main
    combined_str: the string character depiction of the picture at height
    Returns: print_final(height - 1, list): the recursive call on the
    function
    '''
    if len(list) == 0:
        return combined_str
    else:
        if list[0][0] == 'b':
            split_1 = list[0].split(':', 1)
            split_2 = split_1[1].split(',')
            Building_ = Building(split_2[0],split_2[1],split_2[2])
            combined_str += Building_.at_height(height)
        if list[0][0] == 'p':
            split_1 = list[0].split(':', 1)
            split_2 = split_1[1].split(',')
            Park_ = Park(split_2[0],split_2[1])
            combined_str += Park_.at_height(height)
        if list[0][0] == 'e':
            split_1 = list[0].split(':', 1)
            split_2 = split_1[1].split(',')
            EmptyLot_ = EmptyLot(split_2[0],split_2[1])
            combined_str += EmptyLot_.at_height(height)
    return print_street_at_height(height, list[1:], combined_str)

def print_final(height, list):
    '''
    This function is used to call my print_street_at_height function
    and print my final finished picture product.
    Parameters: height: height of the picture product
    list: the split_input list from main
    Returns: print_final(height - 1, list): the recursive call on the
    function
    '''
    width = len(print_street_at_height(0, list, ''))
    if height > (find_height(list, 0) + 1):
        print('+'+'-'*width+'+')
    if height <= find_height(list, 0) and height>= 0:
        print('|'+print_street_at_height(height,list,'')+'|')
    if height < 0:
        print('+'+'-'*width+'+')
        return
    return print_final(height - 1, list)
# =========================================================
def main():
    '''
    This is my main function used to call my functions, classes, and class 
    methods above. Firstly, it will recieve an input and then split that
    input for data usage, finds the height of the 'picture' and then
    prints it.
    '''
    input_ = input('Street: ')
    split_input = input_.split()
    height_ = find_height(split_input, 0)
    print_final(height_+2,split_input)

if __name__ == '__main__':
    main()
