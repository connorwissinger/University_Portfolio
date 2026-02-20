'''
File: writer_bot.py
Author: Arsha Wissinger
Purpose: This file is used to take a text input, a prefix count,
and a word count to then print out generated text using the most
probable words that follow a given prefix, to print these words 10 
to a line.
'''

import random
random.seed(8)

def create_wordlist(fname):
    '''
    This function is used to create a dictionary of all prefixes mapped to
    their respective suffixes. This is done using a for loop and line
    splitting.
    Parameters:fname: the name of the text input file
    Returns:pre_suf: the dict of all prefixes mapped to their suffixes
    '''
    fread = open(fname, 'r')
    pre_suf = {}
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
            for i in range(len(sline)):
                if (last1,last2) not in pre_suf:
                    pre_suf[(last1,last2)] = [w1]
                else:
                    pre_suf[(last1,last2)].append(w1)
                last1 = last2
                last2 = w1
                w1 = w2
                if i >= len(sline)-2:
                    w2 = sline[-1]
                else:
                    w2 = sline[i+2]
    fread.close()
    return pre_suf

def writer_bot(word_dict):
    '''
    This function is used to take the dictionary of prefixes mapped
    to sufixes and create a text out of the list of words to be printed
    Parameters:word_dict: the dict of prefixes mapped to suffixes
    Returns:word_list: the list of words that were formed
    '''
    word_list = []
    count = 0
    for keys in word_dict:
        if count == 0:
            w1 = keys[0]
            w2 = keys[1]
            pre = (w1,w2)
        while pre in word_dict:
            if len(word_dict[pre]) > 1:
                length = len(word_dict[pre])
                ran_num = random.randint(0,length-1)
                w3 = word_dict[pre][ran_num]
                word_list.append(w3)
                w1 = w2
                w2 = w3
                pre = (w1,w2)
            else:
                w3 = word_dict[pre][0]
                word_list.append(word_dict[pre][0])
                w1 = w2
                w2 = w3
                pre = (w1,w2)
        count+=1
    return word_list

def print_wordlist(word_list, word_count):
    '''
    This function is used to print the list of words in increments of 10
    for any size of wordlist.
    Parameters:word_list: the list of words to be printed
    word_count: the ammount of words to be printed
    Returns:None
    '''
    for i in range(0,word_count,10):
        if i+10>word_count:
            print(' '.join(word_list[i:word_count]))
        else:
            print(' '.join(word_list[i:i+10])) 
            
# =========================================================
def main():
    '''
    This is my main function, the purpose of this function is to call
    and assign values to the functions above such as, create_table, 
    writing_text, and print_wordlist.
    Parameters:None
    Returns:None
    '''
    fname = input()
    prefix_s = input()
    num_words = input()
    word_list = writer_bot(create_wordlist(fname))
    print_wordlist(word_list, int(num_words))


if __name__ == '__main__':
    main()