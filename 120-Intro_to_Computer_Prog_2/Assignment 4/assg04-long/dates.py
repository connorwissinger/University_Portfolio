'''
File: dates.py
Author: Arsha Wissinger
Purpose: This program is used to take a list of date inputs from
an input file, and creates a database holding the dates as keys paired to the
events as values. This can be used to recall all events on a given date.
'''

class Date:
    '''
    This class is used to describe a date using methods add_event, get_date,
    get_event and __str__. These methods will return the date and event
    data for an object.
  
    Parameters:
    date: The date of the given event
    event: The event that occured on the given date
  
    Returns: 
    self._date: This returns the date of the event
    self._event: This returns the event's on a given date
    convert_date(self._date): This returns the converted Canonicial
    date
    '''
    # initializes the date and event attribute
    def __init__(self, date, event):
        self._date = date
        self._event = event
    # adds an event to a date
    def add_event(self, dict):
        dict[self._date].append(self._event)
    # returns the date
    def get_date(self):
        return self._date
    # returns the event
    def get_event(self):
        return self._event
    # returns the canonical version of the date
    def __str__(self):
        return c_date(self._date)

class DateSet:
    '''
    This class is used to describe a collection of dates using methods
    add_date and __str__. This is used to build a dictionary of the
    date inputs. 
  
    Parameters: 
    self._dict_: This is a dictionary of dates
    date: The date of an event
    event: The event on a given date

    Returns: 
    self._dict_: The dictionary of all dates and events
    '''
    # initializes the dictionary attribute
    def __init__(self, dict_):
        self._dict_ = dict_
    # adds a date and event to the dictoinary of dates and events
    def add_date(self, date, event):
        self._dict_[date] = [event]
    # returns the entire dictionary
    def __str__(self):
        return self._dict_

def rfname(fname):
    '''
    This function is used to take a text file input and create a dictionary
    of the dates paired to the events that occured on that date.
  
    Parameters: 
    fname: The name of the file
  
    Returns: 
    None
    '''
    fread = open(fname,'r')
    d_dict = {}
    c_dict = DateSet(d_dict)
    for line in fread:
        # variable b is the line split as a list
        b = line.split()
        # iterate through all lines of input
        for i in range(len(b)):
            if ':' in b[i]:
                index_ = i
                break
        # if line is a new date / event
        if b[0] == 'I':
            # if the month is in format Jan, Feb, Mar
            if len(b[1]) == 3:
                if str(c_date(b[1:4])) in d_dict:
                    new_event = Date(c_date(b[1:4]),' '.join(b[index_+1:]))
                    new_event.add_event(d_dict)
                if str(c_date(b[1:4])) not in d_dict:
                    c_dict.add_date(c_date(b[1:4]),' '.join(b[index_+1:]))
            # if the month isn't in format Jan, Feb, Mar
            if len(b[1]) != 3:
                if str(c_date(b[1])) in d_dict:
                    if b[2] != ':':
                        c_dict.add_date(c_date(b[1]),' '.join(b[index_+1:]))
                    new_event = Date(c_date(b[1]),' '.join(b[index_+1:]))
                    new_event.add_event(d_dict)
                if str(c_date(b[1])) not in d_dict:
                    if b[2] != ':':
                        c_dict.add_date(c_date(b[1]),' '.join(b[index_+1:]))
                    c_dict.add_date(c_date(b[1]),' '.join(b[index_+1:]))
        # if line is a return (print dates)
        if b[0] == 'R':
            if len(d_dict) == 0:
                return None
            if len(b[1]) == 3:
                for ans in sorted(d_dict[c_date(b[1:4])]):
                    print(c_date(b[1:4])+':',ans)
            if len(b[1]) != 3:
                for ans in sorted(d_dict[c_date(b[1])]):
                    print(c_date(b[1])+':',ans)
        # checking for illegal operations error
        if b[0] != 'I':
            if b[0] != 'R':
                print('Error - Illegal operation.')
                
def c_date(date_str):
    '''
    This function is used to take a date of any format and transfer it to
    its canonical representation.
  
    Parameters: 
    date_str: The string holding a date to be converted

    Returns: 
    "{:d}-{:d}-{:d}".format(int(yyyy_), int(mm_), int(dd_)): The canonical
    representation of the date.
    '''
    if '/' in date_str:
        date_list = date_str.split('/')
    if '-' in date_str:
        date_list = date_str.split('-')
    if ' ' in date_str:
        date_list = date_str.split()
    if isinstance(date_str, list):
        date_list = date_str
    # if 4 digit year is first value
    if len(date_list[0]) == 4:
        yyyy = date_list[0]
        mm = date_list[1]
        dd = date_list[2]
    # if month is in format Jan, Feb, Mar
    if len(date_list[2]) == 4 or len(date_list[2]) == 5:
        if len(date_list[0]) == 3:
            if date_list[0] == 'Jan':
                mm = 1
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Feb':
                mm = 2
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Mar':
                mm = 3
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Apr':
                mm = 4
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'May':
                mm = 5
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Jun':
                mm = 6
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Jul':
                mm = 7
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Aug':
                mm = 8
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Sep':
                mm = 9
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Oct':
                mm = 10
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Nov':
                mm = 11
                dd = date_list[1]
                yyyy = date_list[2]
            if date_list[0] == 'Dec':
                mm = 12
                dd = date_list[1]
                yyyy = date_list[2]
        # if month is not in format Jan, Feb, Mar
        if len(date_list[0]) != 3:
            mm = date_list[0]
            dd = date_list[1]
            yyyy = date_list[2]
    yyyy_ = str(yyyy).strip(':')
    mm_ = str(mm).strip(':')
    dd_ = str(dd).strip(':')
    return "{:d}-{:d}-{:d}".format(int(yyyy_), int(mm_), int(dd_))
    
# ==========================================================
def main():
    '''
    This is my main function used to call my functions above, taking abc
    as the file name input and transfers that as the argument to rfname.
  
    Parameters: 
    None

    Returns: 
    None
    '''
    abc = input()
    rfname(abc)

if __name__ == '__main__':
    main()
