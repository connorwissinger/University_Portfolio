# asm2.s
# Author: Arsha Wissinger
# This is the code for the asm2 project, implementing functions such as printInts, printWords, and bubbleSort

.data

SPACE:            .asciiz " "
NEWLINE:          .asciiz "\n"
PRINTSTRING:      .asciiz "printInts: About to print "
PRINTINTSTRING:   .asciiz "printInts: About to print an unknown number of elements.  Will stop at a zero element."
ELEMENTS:         .asciiz " elements."
SWAPAT:           .asciiz "Swap at: "
PRINTWORDSSTRING: .asciiz "printWords: There were "
WORDS:            .asciiz " words."

.text

.globl studentMain
studentMain:

	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer
	
	la      $t0, printInts			# initializing printInts to $s0
	lb      $s0, 0($t0)
	la      $t0, printWords			# initializing printWords to $s1
	lb      $s1, 0($t0)
	la      $t0, bubbleSort			# initializing bubbleSort to $s2
	lb      $s2, 0($t0)
	
	la      $t0, printInts_howToFindLen	# initializing printInts_howToFindLen to $s3
	lh      $s3, 0($t0)
	la      $s4, intsArray			# initializing &intsArray to $s4
	la      $s5, intsArray_END		# initializing intsArray_END to $s5
	la      $t0, intsArray_len		# initializing intsArray_len to $s6
	lw      $s6, 0($t0)
	la      $s7, theString			# initializing &theString to $s7

# if (printInts != 0)
# {
#	if (printInts_howToFindLen != 2)
#	{
#		int count;
#		if (printInts_howToFindLen == 0)
#			count = intsArray_len;
#		else
#			count = intsArray_END - intsArray; // remember to divide by 4!
#		printf("printInts: About to print %d elements.\n", count);
#		for (int i=0; i<count; i++)
#			printf("%d\n", intsArray[i];
#		}
#	else
#	{
#		/* searches for a null terminator */
#		int *cur = intsArray; // same as &intsArray[0];
#		printf("printInts: About to print an unknown number of elements. "
#		"Will stop at a zero element.\n"); // all one line!
#		while (*cur != 0)
#		{
#			printf("%d\n", *cur);
#			cur++;
#		}
#	}
# }
# $t0 - intsArray_END - intsArray
# $t1 - 0, index loop variable "i"
# $t2 - &intsArray
# $t3 - array[i]
PRINTINTS:
	beq     $s0,$zero, PRINTWORDS		# checking if printInts is 1, if not skip method
	addi    $t0,$zero,2
	beq     $s3,$t0, NULLTERM		# if printInts_howToFindLen == 2, do the required work
	addi    $t0,$zero,1
	beq     $s3,$t0, STARTEND		# if printInts_howToFindLen == 1, do the required work
	addi    $t0,$s6,0			# $t0 == intsArray_len
	j       PRELOOP
STARTEND:			
    	sub     $t0, $s5,$s4			# $t0 == intsArray_END - intsArray
    	srl     $t0,$t0,2			# bitshift end - start by 2 to the right
PRELOOP:
    	addi    $v0, $zero,4			# print_str(PRINTSTRING), prints string "printInts: About to print "
	la      $a0,PRINTSTRING
	syscall
	addi    $v0, $zero,1			# print_int(count($t0)), prints the integer value of count
	add     $a0,$t0,$zero
	syscall
	addi    $v0, $zero,4			# print_str(ELEMENTS), prints string " elements."
	la      $a0,ELEMENTS
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	
	addi    $t1,$zero,0			# $t1 = 0, index loop variable "i"
	la      $t2, intsArray			# &intsArray = t2
LOOP:
    	beq     $t0,$t1, PRINTWORDS		# if i == count, go to next method
	lw      $t3, 0($t2)			# getting the word in the array at the given incremented index
	addi    $t2,$t2,4			# incrementing $t2, to get the next array int
	
      	addi    $v0, $zero,1			# print_int(array[i]), prints the integer value of array[i]
	add     $a0,$t3,$zero
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	
    	addi    $t1,$t1,1			# incrementing $t1 or "i" index variable
   	j       LOOP
NULLTERM:
    	la      $t2, intsArray			# &intsArray = t2
    	addi    $v0, $zero,4			# print_str(PRINTINTSTRING), prints string "printInts: About to print an unknown number of elements.  Will stop at a zero element."
	la      $a0,PRINTINTSTRING
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
WHILELOOP:
	lw      $t3, 0($t2)			# getting the word in the array at the given incremented index
    	beq     $t3,$zero, PRINTWORDS		# if array[i] == 0, go to next method
	addi    $t2,$t2,4			# incrementing $t2, to get the next array int
	
	addi    $v0, $zero,1			# print_int(array[i]), prints the integer value of array[i]
	add     $a0,$t3,$zero
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	j       WHILELOOP
# This method parses a string and returns the number of words in the string and prints them	
# if (printWords != 0)
# {
#	char *start = theString;
#	char *cur = start;
#	int count = 1;
#	while (*cur != ’\0’) // null terminator. ASCII value is 0x00
#	{
#		if (*cur == ’ ’)
#		{
#			*cur = ’\0’;
#			count++;
#		}
#		cur++;
#	}
#	printf("printWords: There were %d words.\n", count);
#	while (cur >= start)
#	{
#		if (cur == start || cur[-1] == ’\0’)
#			print("%s\n", cur);
#			cur--;
#		}
#	}
# $t0 - current	
# $t1 - *current
# $t2 - count
# $t3 - start
# $t4 - space
PRINTWORDS:
	beq     $s1,$zero, BUBBLESORT		# checking if printWords is 1, if not skip method
	addi    $t3, $s7,0			# $t3 = start
	addi    $t0, $s7,0			# $t0 = current
	addi    $t1, $s7,0			# $t1 = *current
	addi    $t2, $zero,0			# $t2 = count
	addi    $t4, $zero,' '			# $t4 = space
PRINTLOOP:
	lb      $t1, 0($t0)			# $t1 = *current
	beq     $t1,$zero,AFTER			# if *current == null terminator, go to AFTER
	bne     $t1,$t4,INDEXPRINT		# if *current != blank space index the loop and keep looking
	sb      $zero, 0($t0)			# set the value at current from space to null terminator 
	addi    $t2,$t2,1			# increment count
INDEXPRINT:
	addi    $t0,$t0,1			# index current
	j       PRINTLOOP
AFTER:
	addi    $t2,$t2,1			# add the last word to count after finding null terminator
	
	addi    $v0, $zero,4			# print_str(PRINTWORDSSTRING), prints string "printWords: There were "
	la      $a0,PRINTWORDSSTRING
	syscall
	addi    $v0, $zero,1			# print_int(count), prints the integer value of count
	add     $a0,$t2,$zero
	syscall
	addi    $v0, $zero,4			# print_str(WORDS), prints string " words."
	la      $a0,WORDS
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
WHILEPRINT:
	slt     $t4, $t0,$t3			# if current < start, break
	bne     $t4,$zero,BUBBLESORT
	lb      $t1, -1($t0)			# $t1 = *current
	bne     $t1,$zero,WHILEINDEX
	
	addi    $v0, $zero,4			# print_str(current), prints string value of current
	addi    $a0,$t0,0		
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
WHILEINDEX:
	addi    $t0,$t0,-1			# reverse increment "i" aka current
	j       WHILEPRINT
	
# This method implements a bubblesort using arrays.
# if (bubbleSort != 0)
# {
#	for (int i=0; i<intsArray_len; i++)
#		for (int j=0; j<intsArray_len-1; j++)
#			if (intsArray[j] > intsArray[j+1])
#			{
#				print("Swap at: %d\n", j);
#				int tmp = intsArray[j];
#				intsArray[j] = intsArray[j+1];
#				intsArray[j+1] = tmp;
#	}
# }
# $t0 - i
# $t1 - j
# $t6 - array.length() - 1
# $t2 - &array
# $t3 - array[j]
# $t4 - array[j + 1]
BUBBLESORT:
	beq     $s2,$zero, DONE			# checking if bubbleSort is 1, if not skip method
	addi    $t0,$zero,0			# $t0 or "i" = 0
	addi    $t6,$s6,-1			# $t6 == array.length() - 1
OUTER:
    	beq     $t0,$s6,DONE			# if i == array.length(), terminate and end method
    	addi    $t1,$zero,0			# initializing $t1 or "j" inner loop index variable
    	la      $t2, intsArray			# &intsArray = t2
INNER:  	
    	lw      $t3, 0($t2)			# getting the word in the array at the given incremented index
	lw      $t4, 4($t2)			# getting the word in the array at the given incremented index
	
	beq     $t3, $t4,NEXT
    	slt     $t7, $t3,$t4			# $t7 = $t3<$t4
    	bne     $t7,$zero,NEXT			# if $t7 == 0, dont change anything
    	
    	sw      $t4, 0($t2)			# store $t4 into $t3	
    	sw      $t3, 4($t2)			# store $t3 into $t4
    	
    	addi    $v0, $zero,4			# print_str(SWAPAT), prints string "Swap at: "
	la      $a0,SWAPAT
	syscall
	addi    $v0, $zero,1			# print_int(j), prints the integer value of j
	add     $a0,$t1,$zero
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
NEXT:
	addi    $t2,$t2,4			# increments the array to access the next variable
    	addi    $t1,$t1,1			# incrementing j the inner loop index variable
    	beq     $t1,$t6,INCOUNTER		# if j == array.length() - 1, go to outer loop
    	j       INNER
INCOUNTER:
	addi    $t0,$t0,1			# incrementing i the outer loop index variable
	j       OUTER
DONE:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code
