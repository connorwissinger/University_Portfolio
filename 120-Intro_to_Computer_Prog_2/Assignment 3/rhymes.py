'''
File: rhymes.py
Author: Arsha Wissinger
Purpose: To create a dictionary of all words paired to their pronunciation,
and printing all of the words that rhyme with the chosen input word.
'''

def read_dict():
    '''
    This function is used to read a text file input and make a dictionary
    mapping all words as keys to their phoneme breakdown. Multiple variations
    of phonemes will be multiple elements of a key.
  
    Parameters: None
  
    Returns:
    pdict: A dictionary containing keys mapped to their phonemes
    '''
    a = input()
    open_b = open(a,'r')
    pdict = {}
    for line in open_b:
        b = line.strip().split()
        if b[0] not in pdict:
            pdict[b[0]] = [b[1:]]
        else:
            pdict[b[0]].append(b[1:])
    return pdict

def primary_stress_position(phoneme_list):
    '''
    This function is used to find the location of the primary stress syllable.
    The index is returned.
  
    Parameters:
    phoneme_list: A list of a word's phonemes
  
    Returns:
    i: the index variable holding the location of the primary syllable
    '''
    for i in range(len(phoneme_list)):
        if '1' in phoneme_list[i]:
            return i

def find_word(pdict, word):
    '''
    This function takes the pdict dictionary made in read_dict and the 
    word input from main to find the location of the primary syllable, 
    the value prior to it, and all that comes after it.
  
    Parameters:
    pdict: The dictionary from read_dict mapping words to
    their phonemes
    word: The word input from main
  
    Returns:
    list1: This is a list with the first element being the phoneme before
    the primary syllable and the second element being the primary syllable
    and everything after
    '''
    list1 = []
    for i in range(len(pdict[word])):
        if len(pdict[word][i]) > 1:
            b = primary_stress_position(pdict[word][i])
        else:
            b = primary_stress_position(pdict[word])
        if b != 0:
            list2 = []
            list2.append(pdict[word][i][b-1])
            list2.append(pdict[word][i][b:])
            list1.append(list2)
        if b == 0:
            list2 = []
            list2.append('')
            list2.append(pdict[word][i][b:])
            list1.append(list2)
    return list1

def is_rhyme(pdict, word):
    '''
    Takes the list from the find_word function and compares it to 
    an updating list of every words sequence of phonemes. Words that
    are perfect rhymes are appended to rhyme_words list.
  
    Parameters:
    pdict: dictionary mapping words as keys to their sequence of 
    phonemes
    word: the input word to be tested for rhyming pairs
  
    Returns:
    rhyme_words: A list of all words that are perfect rhymes with
    the word argument.
    '''
    rhyme_words = []
    # iterating through keys
    for key in pdict:
        num = 0
        # iterating through elements of a key
        for element in pdict[key]:
            temp_1 = []
            a = primary_stress_position(pdict[key][0])
            # if primary syllable is not the first phoneme
            if a != 0:
                # skip words without a primary syllable
                if a == None:
                    continue
                temp_2 = []
                temp_2.append(pdict[key][num][a-1])
                temp_2.append(pdict[key][num][a:])
                temp_1.append(temp_2)
                for i in range(len(temp_1)):
                    if temp_1[i][0] != find_word(pdict,word)[0][0]:
                        if temp_1[i][1] == find_word(pdict,word)[0][1:][0]:
                            rhyme_words.append(key)
                    # if there are two variations of phonemes
                    if len(find_word(pdict,word)) >= 2:
                        if temp_1[i][0] != find_word(pdict,word)[1][0]:
                            if temp_1[i][1]==find_word(pdict,word)[1][1:][0]:
                                rhyme_words.append(key)
                    # if there are 3 versions of phonemes
                    if len(find_word(pdict,word)) >= 3:
                        if temp_1[i][0] != find_word(pdict,word)[2][0]:
                            if temp_1[i][1]==find_word(pdict,word)[2][1:][0]:
                                rhyme_words.append(key)
            # if primary syllable is the first phoneme
            if a == 0:
                temp_2 = []
                temp_2.append('')
                temp_2.append(pdict[key][num][a:])
                temp_1.append(temp_2)
                for i in range(len(temp_1)):
                    if temp_1[i][0] != find_word(pdict,word)[0][0]:
                        if temp_1[i][1] == find_word(pdict,word)[0][1:][0]:
                            rhyme_words.append(key)
                    # if there are two variations of phonemes
                    if len(find_word(pdict,word)) >= 2:
                        if temp_1[i][0] != find_word(pdict,word)[1][0]:
                            if temp_1[i][1]==find_word(pdict,word)[1][1:][0]:
                                rhyme_words.append(key)
                    # if there are 3 versions of phonemes
                    if len(find_word(pdict,word)) >= 3:
                        if temp_1[i][0] != find_word(pdict,word)[2][0]:
                            if temp_1[i][1]==find_word(pdict,word)[2][1:][0]:
                                rhyme_words.append(key)
            num+=1
    rhyme_words.sort()
    return rhyme_words



# =========================================================
def main():
    '''
    This is my main function unsed to call my previous functions, read_dict()
    and is_rhyme(). This function also takes a word input for the functions
    to use.
  
    Parameters: None
  
    Returns: None
    '''
    
    abc = read_dict()
    word = input().upper()
    xyz = is_rhyme(abc,word)
    for word_ in xyz:
        print(word_)
    

if __name__ == '__main__':
    main()
