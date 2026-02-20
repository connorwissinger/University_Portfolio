'''
File: bball.py
Author: Arsha Wissinger
Purpose: This program is used to take data on sports teams including
their name, conference, and winrate, and sorts the data into
different team and conference objects, and returns the comference with
the highest winrate.
'''

class Team:
    '''
    This class is used to take and create a team, with the team name,
    conference, wins, and losses to find the win loss ratio.
    '''
    def __init__(self,line):
        '''
        This method initializes instance variables self._team_name and self._conference
        Parameters: Line: This is the line for the input
        Returns: None
        '''
        self._line = line
        l_line = line.split()
        win_rate_totals = []
        start = 0
        end = 0
        win_rate = 0
        if l_line[0][0] == '#':
            return
        for i in range(len(l_line)):
            if l_line[i][0] == '(':
                start = i
            if l_line[i][-1] == ')':
                end = i
        team_name = ' '.join(l_line[0:start])
        self._team_name = team_name
        team_conference = ' '.join(l_line[start:end+1])
        self._team_conference = team_conference
        if int(l_line[-1]) == 0:
            win_rate == 100
            self._win_rate = win_rate
            win_rate_totals.append(self._win_rate)
        else:
            win_rate=int(l_line[-2])/(int(l_line[-2])+int(l_line[-1]))
            self._win_rate = win_rate

    def name(self):
        '''
        This method returns or 'gets' the name of the team
        Parameters: None
        Returns: self._team_name: The name of the team
        '''
        return self._team_name

    def conf(self):
        '''
        This method returns or 'gets' the name of the conference
        Parameters: None
        Returns: self._team_conference: The name of the conference
        '''
        return self._team_conference

    def win_ratio(self):
        '''
        This method returns or 'gets' the winrate of the team
        Parameters: None
        Returns: self._win_rate: The winrate of the team
        '''
        return self._win_rate
    
    def __str__(self):
        '''
        This method returns a string representation of a team object
        Parameters: None
        Returns: the string representation of a team and its winrate
        '''
        return "{} : {}".format(self._team_name,self._win_rate)

class Conference:
    '''
    This class is used to take the given teams and sort them into their
    conferences while calculating the win rate average for each given 
    conference.
    '''
    def __init__(self,conf):
        '''
        This method Initializes the conference instance variable
        Parameters: conf: the conference for a given team
        Returns: None
        '''
        self._conf = conf
        self._team_list = []
        self._win_ratio = ''

    def __contains__(self,team):
        '''
        This method checks if a team is present within self._team_list
        Parameters: team: the team name of a given team
        Returns: True: if a team is in a list 
        False: if the team is not in a list
        '''

        if team in self._team_list:
            return True
        else:
            return False

    def name(self):
        '''
        This method returns the name of a conference
        Parameters: None
        Returns: self._conf: the conference for a given team
        '''
        return self._conf

    def add(self,team):
        '''
        This method adds a team to the list of teams
        Parameters: Team: the name of the team
        Returns: None
        '''
        self._team_list.append(team)

    def win_ratio_avg(self):
        '''
        This method returns the average win ratio of a given conference
        Parameters: None
        Returns: self._avg: the average of a conference
        '''
        list_len = len(self._team_list)
        total = 0
        for i in range(list_len):
            total += float(self._team_list[i].win_ratio())
            self._avg = float(total) / float(list_len)
        return self._avg

    def __str__(self):
        '''
        This method returns a string representation of a given conference
        Parameters: None
        Returns: string representation of a conference
        '''
        return "{} : {}".format(self.name(), self.win_ratio_avg())

class ConferenceSet:
    '''
    This class is used to have a collection of conferences and return data
    surrounding teams and their respective conferences including the
    best conference win ratos.
    '''
    def __init__(self):
        '''
        This method initializes the lists for the conferences, averages, and
        the names of the conferences with the highest averages
        Parameters: None
        Returns: None
        '''
        self._conf_list = {}
        self._conf_avgs = []
        self._conf_max_name = []

    def add(self,team):
        '''
        This method adds a team to the conferenceset
        Parameters: team: the name of the team
        Returns: None
        '''
        if team.conf() in self._conf_list:
            self._conf_list.append(Conference(team.comf()))
        if team.conf() not in self._conf_list:
            self._conf_list[team.conf()].add(team)

    def best(self):
        '''
        This method initializes the lists for the conferences, averages, and
        Parameters: None
        Returns: self._conf_max_name: the name of the conference that
        has the highest win ratio
        '''
        highest_ave = 0
        for conf in self._conf_list:
            self._conf_avgs.append(int(conf.win_ratio()))
        highest_ave = int(max(self._conf_avgs))
        for conf in self._conf_list:
            if int(conf.win_ratio_avg()) == highest_ave:
                self._conf_max_name.append(conf)
        return self._conf_max_name
    
# =========================================================
def main():
    '''
    This is my main function used to fill and define the classes above
    using an input as the file name.
    Parameters: 
    None
    Returns: 
    None
    '''
    conf_set = ConferenceSet()
    fname = input()
    f_read = open(fname,'r')
    for line in f_read:
        fill_team = Team(line)
        conf_set.add(fill_team)
        final_conf_list = conf_set.best()

    for i in final_conf_list:
        print(i)
        

if __name__ == '__main__':
    main()
