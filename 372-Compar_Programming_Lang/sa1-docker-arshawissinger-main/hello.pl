/* Hello World in Prolog

   usage:
     swipl -q -f hello.pl
*/
:- initialization(proc1).

proc1 :-
    write('Hello'), tab(4), write('World!\n'),    
    halt.
