'''
File: battleship.py
Author: Arsha Wissinger
Purpose: The purpose of this assignment is to create the game of
battleship, using player 1's ship placements and player 2's guesses
'''

import sys

class GridPos:
    '''
    This class is used to create a grid position object at each
    slot on the battleship board.
    self._x is the x coordinate position. Type integer
    self._y is the y coordinate position. Type integer
    self._ship tracks whether there is a ship at that gridpos. Type boolean
    self._guess tracks whether there has been a guess on that position.
    Type boolean
    '''
    def __init__(self, xpos, ypos):
        self._x = xpos
        self._y = ypos
        self._ship = None
        self._guess = None

    def __str__(self):
        '''
        This special method returns a string representation of my GridPos
        object.
        Parameters: None
        Returns: None
        '''
        print((self._x,self._y), self._ship, self._guess)

class Board:
    '''
    This class is used to create a board object that holds a 10x10 grid
    of grid positions.
    self._grid is my board holding the grid positions.
    self._ships is my dictionary of ships mapped to their coordinates.
    '''
    def __init__(self):
        self._grid = [[],[],[],[],[],[],[],[],[],[]]
        self._ships = {}

    def create_grid(self):
        '''
        This method is used to populate my self._grid with gridpos 
        objects.
        Parameters: None
        Returns: None
        '''
        for i in range(10):
            self._grid[0].append(GridPos(0,i))
        for i in range(10):
            self._grid[1].append(GridPos(1,i))
        for i in range(10):
            self._grid[2].append(GridPos(2,i))
        for i in range(10):
            self._grid[3].append(GridPos(3,i))
        for i in range(10):
            self._grid[4].append(GridPos(4,i))
        for i in range(10):
            self._grid[5].append(GridPos(5,i))
        for i in range(10):
            self._grid[6].append(GridPos(6,i))
        for i in range(10):
            self._grid[7].append(GridPos(7,i))
        for i in range(10):
            self._grid[8].append(GridPos(8,i))
        for i in range(10):
            self._grid[9].append(GridPos(9,i))

    def show_grid(self):
        '''
        This method is used to print out a visual representation of the
        board object with all ships included.
        Parameters: None
        Returns: None
        '''
        for i in range(-9,1):
            print_line = []
            for j in range(0,10):
                if self._grid[-i][j]._ship == None:
                    print_line.append('.')
                else:
                    print_line.append(self._grid[-i][j]._ship._ship_type)
            print(''.join(print_line))

    def place_one_ship(self, string):
        '''
        This method is used to place a ship on the board along with
        initializing all of its properties.
        Parameters: string: a string representating the ship to be placed.
        Returns: None
        '''
        mystr = string.split()
        self._ships[mystr[0]] = []
        self.ship_list(mystr)
        aship = Ship(mystr[0])
        if mystr[2] == mystr[4]:
            if int(mystr[3]) < int(mystr[1]):
                for i in range(int(mystr[3]),int(mystr[1])+1):
                    self._grid[int(mystr[2])][i]._ship = aship
            else:
                for i in range(int(mystr[1]),int(mystr[3])+1):
                    self._grid[int(mystr[2])][i]._ship = aship
        else:
            if mystr[2] > mystr[4]:
                for i in range(int(mystr[4]),int(mystr[2])+1):
                    self._grid[i][int(mystr[1])]._ship = aship
            else:
                for i in range(int(mystr[2]),int(mystr[4])+1):
                    self._grid[i][int(mystr[1])]._ship = aship

    def check_guess(self, string):
        '''
        This method is used to check if the guess landed on a ship, if the
        player missed a ship, or if he has hit the same spot twice.
        Parameters: string: a string representation of the player guess
        Returns: None
        '''
        guess = string.split()
        if len(guess) <= 1:
            return
        if int(guess[0]) > 9 or int(guess[1]) > 9:
            print('illegal guess')
            return
        if self._grid[int(guess[1])][int(guess[0])]._ship != None:
            stype = self._grid[int(guess[1])][int(guess[0])]._ship._ship_type
            ssize = self._grid[int(guess[1])][int(guess[0])]._ship._ship_size
            if self._grid[int(guess[1])][int(guess[0])]._guess != None:
                print('hit (again)')
            else:
                if len(self._ships[stype]) == ssize:
                    self._ships[stype].pop(self.ship_index(stype,guess))
                    self._grid[int(guess[1])][int(guess[0])]._guess = True
                    print('hit')
                else:
                    self._ships[stype].pop(self.ship_index(stype,guess))
                    self._grid[int(guess[1])][int(guess[0])]._guess = True
                    if self.check_sunk(stype) == True:
                        print("{} sunk".format(stype))
                        return
                    print('hit')
        if self._grid[int(guess[1])][int(guess[0])]._ship == None:
            if self._grid[int(guess[1])][int(guess[0])]._guess == None:
                print('miss')
                self._grid[int(guess[1])][int(guess[0])]._guess = True
            else:
                print('miss (again)')

    def ship_index(self, ship_type, guess):
        '''
        This function locates position of a ship within the ship dictionary
        to find the coordinates where the ship has not been hit from.
        Parameters: ship_type: the type of ship to search for
        guess: the guess of player 2
        Returns: i: the index location of the ship coordinate
        '''
        for i in range(len(self._ships[ship_type])):
            # print(ship_type,self._ships[ship_type][i], guess)
            if self._ships[ship_type][i] == [guess[0],guess[1]]:
                return i
            
    def check_sunk(self, stype):
        '''
        This method checks if a ship has been sunk or if any parts of the ship
        has yet to be hit.  
        Parameters: stype: the type of ship
        Returns: True: if the ship has been sunk
        False: if the ship has not been sunk
        '''
        if len(self._ships[stype]) == 0:
            return True
        else:
            return False
        
    def check_win(self):
        '''
        This method is used to check if a player has won, by seeing if
        there are any remaining ship coordinates.
        Parameters: None
        Returns: None
        '''
        check_list = []
        for key in self._ships:
            check_list.append(self._ships[key])
        if check_list == [[],[],[],[],[]]:
            print("all ships sunk: game over")
            sys.exit(0)

    def ship_list(self, string):
        '''
        This method creats a list of all the ships coordinates
        and maps that as values to the key names of the ships.
        Parameters: string: a string representation of a ship
        Returns: None
        '''
        if int(string[2]) == int(string[4]):
            if int(string[1]) < int(string[3]):
                for i in range(int(string[1]),int(string[3])+1):
                    self._ships[string[0]].append([str(i),string[2]])
            else:
                for i in range(int(string[3]),int(string[1])+1):
                    self._ships[string[0]].append([str(i),string[2]])
        else:
            if int(string[2]) > int(string[4]):
                for i in range(int(string[4]),int(string[2])+1):
                    self._ships[string[0]].append([string[1],str(i)])
            else:
                for i in range(int(string[2]),int(string[4])+1):
                    self._ships[string[0]].append([string[1],str(i)])
                
class Ship:
    '''
    This class is used to create and assign a ship object that holds
    information regarding the ship such as,
    ship_type: the type of ship. Type string
    ship_size: the size of the ship. Type integer
    self._grid_pos: the location of the ships. Type list
    self._not_hit: if the ship has been hit or not and if so at what coords.
    Type list
    '''
    def __init__(self, ship_type):
        self._ship_type = ship_type
        if self._ship_type == 'A':
            self._ship_size = 5
        if self._ship_type == 'B':
            self._ship_size = 4
        if self._ship_type == 'S':
            self._ship_size = 3
        if self._ship_type == 'D':
            self._ship_size = 3
        if self._ship_type == 'P':
            self._ship_size = 2
        self._grid_pos = []
        self._not_hit = []

    def __str__(self):
        '''
        This special method returns a string representation of my ship
        object.
        Parameters: None
        Returns: None
        '''
        print(self._ship_type,self._ship_size,self._grid_pos,self._not_hit)

def check_errors(alist):
    '''
    This is one of my check for errors functions that is used to check if
    there is a placement errors involving too many or too few ships, along
    with checking for repeat ships and ships that are off the board.
    Parameters: alist: the list of ships
    Returns: None
    '''
    new = []
    if len(alist) > 5 or len(alist) < 5:
        print("ERROR: fleet composition incorrect")
        sys.exit(0)
    for i in range(len(alist)):
        if alist[i][0] in new:
            print("ERROR: fleet composition incorrect")
            sys.exit(0)
        if alist[i][0] not in new:
            new.append(alist[i][0])
    for i in range(len(alist)):
        strsplit = alist[i].split()
        for j in range(len(strsplit)):
            if len(strsplit[j]) > 1:
                print("ERROR: ship out-of-bounds: "+alist[i])
                sys.exit(0)
        for j in range(len(strsplit)):
            if strsplit[1] != strsplit[3]:
                if strsplit[2] != strsplit[4]:
                    print("ERROR: ship not horizontal or vertical: "+alist[i])
                    sys.exit(0)
            if strsplit[2] != strsplit[4]:
                if strsplit[1] != strsplit[3]:
                    print("ERROR: ship not horizontal or vertical: "+alist[i])
                    sys.exit(0)

def check_errors2(thelist):
    '''
    This is one of my check for errors functions that is used to check if the
    ship size is the right size for ship types A, B and S.
    Parameters: thelist: the list of ships
    Returns: None
    '''
    for i in range(len(thelist)):
        alist = thelist[i].split()
        if alist[0] == 'A':
            if alist[1] == alist[3]:
                if abs(int(alist[2])-int(alist[4])) != 4:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
            else:
                if abs(int(alist[1])-int(alist[3])) != 4:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
        if alist[0] == 'B':
            if alist[1] == alist[3]:
                if abs(int(alist[2])-int(alist[4])) != 3:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
            else:
                if abs(int(alist[1])-int(alist[3])) != 3:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
        if alist[0] == 'S':
            if alist[1] == alist[3]:
                if abs(int(alist[2])-int(alist[4])) != 2:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
            else:
                if abs(int(alist[1])-int(alist[3])) != 2:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)

def check_errors3(thelist):
    '''
    This is one of my check for errors functions that is used to check if
    the ship size is the right size for types D and P.
    Parameters: thelist: the list of ships
    Returns: None
    '''
    for i in range(len(thelist)):
        alist = thelist[i].split()
        if alist[0] == 'D':
            if alist[1] == alist[3]:
                if abs(int(alist[2])-int(alist[4])) != 2:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
            else:
                if abs(int(alist[1])-int(alist[3])) != 2:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
        if alist[0] == 'P':
            if alist[1] == alist[3]:
                if abs(int(alist[2])-int(alist[4])) != 1:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)
            else:
                if abs(int(alist[1])-int(alist[3])) != 1:
                    print("ERROR: incorrect ship size: "+thelist[i])
                    sys.exit(0)

def check_errors4(alist):
    '''
    This is one of my check for errors functions that is used to check if
    there is any overlapping ships regardless of type.
    Parameters: alist: the list of ships
    Returns: None
    '''
    ship_list = []
    for i in range(len(alist)):
        aline = alist[i].split()
        if aline[2] == aline[4]:
            if aline[1] < aline[3]:
                for j in range(int(aline[1]),int(aline[3])+1):
                    if [str(j),aline[2]] not in ship_list:
                        ship_list.append([str(j),aline[2]])
                    else:
                        print("ERROR: overlapping ship: " + alist[i])
                        sys.exit(0)
            else:
                for j in range(int(aline[3]),int(aline[1])+1):
                    if [str(j),aline[2]] not in ship_list:
                        ship_list.append([str(j),aline[2]])
                    else:
                        print("ERROR: overlapping ship: " + alist[i])
                        sys.exit(0)
        else:
            if aline[2] < aline[4]:
                for j in range(int(aline[2]),int(aline[4])+1):
                    if [aline[1],str(j)] not in ship_list:
                        ship_list.append([aline[1],str(j)])
                    else:
                        print("ERROR: overlapping ship: " + alist[i])
                        sys.exit(0)
            else:
                for j in range(int(aline[4]),int(aline[2])+1):
                    if [aline[1],str(j)] not in ship_list:
                        ship_list.append([aline[1],str(j)])
                    else:
                        print("ERROR: overlapping ship: " + alist[i])
                        sys.exit(0)

# =========================================================
def main():
    '''
    This is my main function used to call my classes, class methods, and error
    functions defined above. This function creates a board, defines the grid
    positions, places the ships, and checks the guesses.
    Parameters: None
    Returns: None
    '''
    a = Board()
    a.create_grid()
    placement_file = input()
    guess_file = input()
    open_pf = open(placement_file, 'r')
    open_guess = open(guess_file, 'r')
    placement_list = []
    guess_list = []
    for line in open_pf:
        placement_list.append(line.strip())
    check_errors(placement_list)
    check_errors2(placement_list)
    check_errors3(placement_list)
    check_errors4(placement_list)
    for i in range(len(placement_list)):
        a.place_one_ship(placement_list[i])
    for line in open_guess:
        guess_list.append(line.strip())
    for i in range(len(guess_list)):
        a.check_guess(guess_list[i])
        a.check_win()

if __name__ == '__main__':
    main()
