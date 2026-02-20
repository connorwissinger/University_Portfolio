'''
File: pokemon.py
Author: Arsha Wissinger
Date: 9/6/23
Class: CSC 120
Purpose: Compute the maximum average values for various Pokemon 
attributes and answer queries about them
'''

def pokemon(fname):
    '''
    This function recieves a csv file input regarding pokemon
    and converts the csv into a python dictionary.
    
    Parameters:
    fname: The name of the file
    
    Returns: 
    pokemon_dict: The newly formatted dictionary of pokemon
    '''
    pokemon_dict = {}
    file_read = open(fname,'r')
    for line in file_read:
        if line[0] != '#':
            clean_line = line.strip().split(',')
            key = clean_line[1]
            pokemon_dict[key] = [clean_line[2:]]
    return pokemon_dict

def pokemon_type(pdict):
    '''
    This function recieves a csv file input regarding pokemon
    and converts the csv into a python dictionary.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    pokemon_type: A refined dictionary excluding unnessecary information
    '''
    pokemon_type = {}
    values_list = []
    
    a = pdict.values()
    for i in a:
        values_list.append(i)
    for i in range(len(values_list)):
        if values_list[i][0][0] not in pokemon_type:
            pokemon_type[values_list[i][0][0]] = [values_list[i][0][2:]]
        else:
            pokemon_type[values_list[i][0][0]].append(values_list[i][0][2:])
    return pokemon_type

def pokemon_averages(pdict):
    '''
    This function takes a dictionary argument and finds the pokemon stat 
    averages.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    total_dict: A dictionary containing the pokemon types matched to 
    their averages.
    '''
    ave_strength = {}
    ave_hp = {}
    ave_attack = {}
    ave_defense = {}
    ave_special_attack = {}
    ave_special_defense = {}
    ave_speed = {}
    total_dict = {}

    # strength
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_strength:
                ave_strength[i] = [(pdict[i][j][0])]
            else:
                ave_strength[i].append(pdict[i][j][0])

    # hp
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_hp:
                ave_hp[i] = [(pdict[i][j][1])]
            else:
                ave_hp[i].append(pdict[i][j][1])

    # attack
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_attack:
                ave_attack[i] = [(pdict[i][j][2])]
            else:
                ave_attack[i].append(pdict[i][j][2])

    # defense
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_defense:
                ave_defense[i] = [(pdict[i][j][3])]
            else:
                ave_defense[i].append(pdict[i][j][3])

    # special attack
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_special_attack:
                ave_special_attack[i] = [(pdict[i][j][4])]
            else:
                ave_special_attack[i].append(pdict[i][j][4])

    # special defense
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_special_defense:
                ave_special_defense[i] = [(pdict[i][j][5])]
            else:
                ave_special_defense[i].append(pdict[i][j][5])        

    # speed
    for i in pdict:
        for j in range(len(pdict[i])):
            if i not in ave_speed:
                ave_speed[i] = [(pdict[i][j][6])]
            else:
                ave_speed[i].append(pdict[i][j][6])    
    
    # strength
    str_ave = []
    for i in ave_strength:
        total = 0
        for j in range(len(ave_strength[i])):
            total += int(ave_strength[i][j])
        ave_total = total / len(ave_strength[i])
        str_ave.append(ave_total)
    y = 0
    for i in ave_strength:
        total_dict[i] = [str_ave[y]]
        y += 1

    # hp
    hp_ave = []
    for i in ave_hp:
        total = 0
        for j in range(len(ave_hp[i])):
            total += int(ave_hp[i][j])
        ave_total = total / len(ave_hp[i])
        hp_ave.append(ave_total)
    y = 0
    for i in ave_hp:
        total_dict[i].append(hp_ave[y])
        y += 1

    # attack
    attack_ave = []
    for i in ave_attack:
        total = 0
        for j in range(len(ave_attack[i])):
            total += int(ave_attack[i][j])
        ave_total = total / len(ave_attack[i])
        attack_ave.append(ave_total)
    y = 0
    for i in ave_attack:
        total_dict[i].append(attack_ave[y])
        y += 1

    # defense
    defense_ave = []
    for i in ave_defense:
        total = 0
        for j in range(len(ave_defense[i])):
            total += int(ave_defense[i][j])
        ave_total = total / len(ave_defense[i])
        defense_ave.append(ave_total)
    y = 0
    for i in ave_defense:
        total_dict[i].append(defense_ave[y])
        y += 1

    # special attack
    special_attack_ave = []
    for i in ave_special_attack:
        total = 0
        for j in range(len(ave_special_attack[i])):
            total += int(ave_special_attack[i][j])
        ave_total = total / len(ave_special_attack[i])
        special_attack_ave.append(ave_total)
    y = 0
    for i in ave_attack:
        total_dict[i].append(special_attack_ave[y])
        y += 1

    # special defense
    special_defense_ave = []
    for i in ave_special_defense:
        total = 0
        for j in range(len(ave_special_defense[i])):
            total += int(ave_special_defense[i][j])
        ave_total = total / len(ave_special_defense[i])
        special_defense_ave.append(ave_total)
    y = 0
    for i in ave_special_defense:
        total_dict[i].append(special_defense_ave[y])
        y += 1
    
    # speed
    speed_ave = []
    for i in ave_speed:
        total = 0
        for j in range(len(ave_speed[i])):
            total += int(ave_speed[i][j])
        ave_total = total / len(ave_speed[i])
        speed_ave.append(ave_total)
    y = 0
    for i in ave_speed:
        total_dict[i].append(speed_ave[y])
        y += 1
    return total_dict

def max_strength(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average strength.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][0])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

def max_hp(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average hp.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][1])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

def max_attack(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average attack.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][2])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

def max_defense(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average defense.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][3])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

def max_special_attack(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average special attack.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][4])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

def max_special_defense(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average special defense.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][5])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

def max_speed(pdict):
    '''
    This function takes a dictionary argument and prints out the
    type of pokemon with the highest average speed.
    
    Parameters:
    pdict: The name of the dictionary used
    
    Returns: 
    none
    '''
    a = list(pdict.keys())
    b = list(pdict.values())
    strength_type = []
    ave = []
    for i in range(len(pdict)):
        ave.append(b[i][6])
    max_ave_strength = max(ave)
    for i in range(len(a)):
        if max_ave_strength in b[i]:
            strength_type.append(a[i])
    strength_type.sort()
    for i in range(len(strength_type)):
        print("{}: {}".format(strength_type[i], max_ave_strength))

# ==========================================================
def main():
    '''
    This function calls my previous functions to make a query that
    will continuously recieve inputs until user input stops.
    
    Parameters:
    none
    
    Returns: 
    none
    '''
    fname = input()
    abc = pokemon(fname)
    xyz = pokemon_type(abc)
    input1 = 'asdfa'
    while input1 != '':
        input1 = input().lower()
        if input1.lower() == 'total':
            max_strength(pokemon_averages(xyz))
        elif input1.lower() == 'hp':
            max_hp(pokemon_averages(xyz))
        elif input1.lower() == 'attack':
            max_attack(pokemon_averages(xyz))
        elif input1.lower() == 'defense':
            max_defense(pokemon_averages(xyz))
        elif input1.lower() == 'specialattack':
            max_special_attack(pokemon_averages(xyz))
        elif input1.lower() == 'specialdefense':
            max_special_defense(pokemon_averages(xyz))
        elif input1.lower() == 'speed':
            max_speed(pokemon_averages(xyz))
        else:
            continue



if __name__ == '__main__':
    main()
