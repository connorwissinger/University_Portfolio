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

def create_table(fname):
    '''
    This function is used to create a dictionary of all prefixes mapped to
    their respective suffixes. This is done using a for loop and line
    splitting.
    Parameters:fname: the name of the text input file
    Returns:pre_suf: the dict of all prefixes mapped to their suffixes
    '''
    fread = open(fname, 'r')
    pre_suf = {}
    last_1 = None
    last_2 = None
    for line in fread:
        line_ = line.split()
        if line_ != []:
            # getting words on short lines
            if len(line_) <= 1:
                if (last_2,last_1) not in pre_suf:
                    pre_suf[(last_2,last_1)] = [line_[0]]
                else:
                    pre_suf[(last_2,last_1)].append(line_[0])
            else:
                # getting words regularly
                if last_1 != None and last_2 != None:
                    if (last_2, last_1) not in pre_suf:
                        pre_suf[(last_2, last_1)] = [line_[0]]
                    else:
                        pre_suf[(last_2, last_1)].append(line_[0])
                    if (last_1, line_[0]) not in pre_suf:
                        pre_suf[(last_1, line_[0])] = [line_[1]]
                    else:
                        pre_suf[(last_1, line_[0])].append(line_[1])
                # getting words at the start of each line
                for i in range(len(line_)):
                    if i == 0:
                        w1 = last_2
                        w2 = last_1
                    elif i == 1:
                        w1 = last_1
                        w2 = line_[0]
                    else:
                        w1 = line_[i-2]
                        w2 = line_[i-1]
                    w3 = line_[i]
                    prefix = (w1,w2)
                    if prefix not in pre_suf:
                        pre_suf[prefix] = [w3]
                    else:
                        pre_suf[prefix].append(w3)
                last_1 = line_[-1]
                last_2 = line_[-2]
    return pre_suf

def writing_text(words):
    '''
    This function is used to take the dictionary of prefixes mapped
    to sufixes and create a text out of the list of words to be printed
    Parameters:words: the dict of prefixes mapped to suffixes
    Returns:word_list: the list of words that were formed
    '''
    count = 0
    word_list = []
    for keys in words:
        if count == 0:
            w1 = keys[0]
            w2 = keys[1]
            prefix = (w1,w2)
        if len(words[prefix]) > 1:
            len_ = len(words[prefix]) - 1
            rint = random.randint(0,len_)
            if type(words[prefix][rint]) == list:
                word_list.append(words[prefix][rint][0])
                w1 = w2
                w2 = words[prefix][rint][0]
                prefix = (w1,w2)
            else:
                word_list.append(words[prefix][rint])
                w1 = w2
                w2 = words[prefix][rint]  
                prefix = (w1,w2) 
        else:
            if type(words[prefix]) == list:
                word_list.append(words[prefix][0])
                w1 = w2
                w2 = words[prefix][0]
                prefix = (w1,w2)
            else:
                word_list.append(words[prefix])
                w1 = w2
                w2 = words[prefix]
                prefix = (w1,w2)
        count += 1
    return word_list

def print_wordlist(word_list, word_count):
    '''
    This function is used to print the list of words in increments of 10
    for any size of wordlist.
    Parameters:word_list: the list of words to be printed
    word_count: the ammount of words to be printed
    Returns:None
    '''
    count = 0
    prev_count = 0
    for i in range(word_count):
        if i % 10 == 0:
            count += 10
            print(' '.join(word_list[prev_count:count]))
            prev_count = count
            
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
    word_list = writing_text(create_table(fname))
    print_wordlist(word_list, int(num_words))


if __name__ == '__main__':
    main()


'''
def create_wordlist(fname):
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
    return pre_suf

def writer_bot(word_dict):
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
    for i in range(0,word_count,10):
        if i+10>word_count:
            print(' '.join(word_list[i:word_count]))
        else:
            print(' '.join(word_list[i:i+10]))        

# =========================================================
def main():
    fname = input()
    hash_size = input()
    prefix_s = input()
    if int(prefix_s) < 1:
        print("ERROR: specified prefix size is less than one")
        sys.exit(0)
    num_words = input()
    if int(num_words) < 1:
        print("ERROR: specified size of the generated text is less than one")
        sys.exit(0)
    h_table = Hashtable(int(hash_size))
    a = create_wordlist(fname)
    print_wordlist(writer_bot(a), int(num_words))

if __name__ == '__main__':
    main()

'''