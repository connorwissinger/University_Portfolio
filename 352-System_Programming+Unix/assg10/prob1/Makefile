mymake2: mymake2.o
    gcc -Wall mymake2.o -o mymake2

mymake2.o: mymake2.h mymake2.c
    gcc -Wall -c mymake2.c

.PHONY: clean
clean:
	rm -f *.o mymake2