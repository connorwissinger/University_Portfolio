/*
Solutions for SA4 Assignment, Intro to Prolog

Name: Arsha Wissinger
Time spent on SA4: 2.5 Hours

Collaborators and references: ChatGPT
*/


% grandparent(X, Y): X is a grandparent of Y.
grandparent(X, Y) :-
    parent(X,Z),
    parent(Z,Y).

% siblings(X, Y): X and Y are siblings. True if X and Y share at least one common parent.
siblings(X, Y) :-
    parent(Z, X),
    parent(Z, Y),
    X \= Y.

% auntOrUncle(X, Y): X is either an aunt or uncle of Y.
auntOrUncle(X, Y) :-
    parent(Z, Y),
    siblings(X, Z).

% ancestor(X, Y): X is an ancestor of Y.
ancestor(X, Y) :-
    parent(X, Y);
    parent(P, Y),
    ancestor(X, P).

% friends(X, Y): X and Y are friends, makes the friendship reciprocal.
friends(X, Y) :-
    friend(X, Y);
    friend(Y, X).

% commonFriend(X, Y, Z): Z is a friend of both X and Y.
commonFriend(X, Y, Z) :-
    friend(X, Z);
    friend(Y, Z).

% suggestFriend(X,Y): Suggest X and Y be friends if they have a friend in common and are not already friends, or if they
% follow the same person and are not already friends.
suggestFriend(X, Y) :-
    \+ friends(X, Y),
    ((friends(X, Z), friends(Y, Z);
    follows(X, Z), follows(Y, Z))).

% suggestFollow(X,Y): Suggest that X follow Y if:
% - X follows someone who follows Y and X does not already follow Y,
% - or X follows someone who is friends with Y and X does not already follow Y,
% - or X is friends with someone who follows Y and X does not already follow Y.
suggestFollow(X, Y) :-
    \+ follows(X, Y),
    ((follows(Z, Y),
    follows(X, Z));
    (friends(Z, Y),
    follows(X, Z));
    (follows(Z, Y),
    friends(X, Z))).

% fibonacci(N, F): F is the Nth fibonacci number.
fibonacci(N, F) :-
    (N=0, F=0);
    (N=1, F=1);
    (N>1, 
        First is N-1, 
        Second is N-2, 
        fibonacci(First, TempOne), 
        fibonacci(Second, TempTwo),
        F is TempOne + TempTwo).

% isSet(X): X is a list with unique elements.
isSet([]).
isSet([X|XS]) :-
    \+ member(X, XS),
    isSet(XS).
    
% dupList(X, Y): Y is a List X with each element repeated once.
dupList([], []).
dupList([X|XS], [X, X|YS]) :-
    dupList(XS, YS).

% removeDuplicates(X, Y): Y is the list obtained by removing duplicate elements from X.
removeDuplicates([],[]).
removeDuplicates([X|XS], [X|YS]) :-
    \+ member(X, XS),
    removeDuplicates(XS, YS).
removeDuplicates([X|XS], Y) :-
    member(X, XS),
    removeDuplicates(XS, Y).

% everyOtherOne(X, Y): Y is a list that contains every other element from list X.
everyOtherOne([],[]).
everyOtherOne([X], [X]).
everyOtherOne([X, _|XS], [X|YS]) :-
    everyOtherOne(XS, YS).

% setEq(X, Y): X and Y contain the same elements, regardless of order.
setEq([], []).
setEq(X, Y) :-
    subset(X, Y),
    subset(Y, X).

% subset(Sub, Set): Sub is a subset of Set.
subset([], _).
subset([X|XS], Set) :-
    member(X, Set),
    subset(XS, Set).

% maxList(L, Max): Max is the largest element in the list L.
maxList([X], X).
maxList([X, Y|XS], Max) :-
    X >= Y,
    maxList([X|XS], Max).
maxList([X, Y|XS], Max) :-
    X < Y,
    maxList([Y|XS], Max).