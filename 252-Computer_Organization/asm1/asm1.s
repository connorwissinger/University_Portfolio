# asm1.s
# Author: Arsha Wissinger
# This is the code for the asm1 project 1, implementing functions such as sort, compare, swap, and print 

.data

SORTMSG: .asciiz "Sort Results: "
SPACE: .asciiz " "
NEWLINE: .asciiz "\n"
LESS: .asciiz "LESS"
MORE: .asciiz "MORE"
EQUAL: .asciiz "EQUAL"
CURVALUES: .asciiz "Cur Values: "

.text

.globl studentMain
studentMain:

	addiu $sp, $sp, -24 		# allocate stack space -- default of 24 here
	sw $fp, 0($sp) 			# save caller’s frame pointer
	sw $ra, 4($sp) 			# save return address
	addiu $fp, $sp, 20 		# setup main’s frame pointer
	
	la  $t0, sort			# initializing sort
	lw  $s0, 0($t0)
	la  $t0, compare		# initializing compare
	lw  $s1, 0($t0)
	la  $t0, swap			# initializing swap
	lw  $s2, 0($t0)
	la  $t0, print			# initializing print
	lw  $s3, 0($t0)
	
	la  $t0, alpha			# initializing alpha
	lw  $s4, 0($t0)
	la  $t0, bravo			# initializing bravo
	lw  $s5, 0($t0)
	la  $t0, charlie		# initializing charlie
	lw  $s6, 0($t0)
	la  $t0, delta			# initializing delta
	lw  $s7, 0($t0)

SORT:
	beq $s0,$zero, COMPARE		# checking if sort is 1, if not skip method
	
	LOOP:				# checking if alpha is less than beta, if not then swap them
		slt $t0, $s4,$s5
		bne $t0, $zero, ELSE	# if the alpha and bravo are in the right order, check to see if you can move on
		addi $t1, $s4,0		# if alpha and bravo are not in the right order, swap them
		addi $s4, $s5,0
		addi $s5, $t1,0
	ELSE:				# checking if beta is less than charlie, if not then swap them
		slt $t0, $s5,$s6	
		bne $t0, $zero, CHECK	# if the bravo and charlie are in the right order, check to see if you can move on
		addi $t2, $s5,0		# swap charlie and bravo otherwise
		addi $s5, $s6,0
		addi $s6, $t2,0
	
	CHECK:				# if alpha is the smallest with charlie being the largest, then break, otherwise keep running
		slt $t4, $s4,$s5	
		beq $t4,$zero, LOOP	# if alpha and bravo are not in the right order go back to the loop
		slt $t5, $s5,$s6
		beq $t5,$zero, LOOP	# if bravo and charlie are not in the right order go back to the loop
	
	addi $v0, $zero,4		# print_str(SORTMSG), prints "Sort Results: "
	la $a0,SORTMSG
	syscall
	
	addi $v0, $zero,1		# print_str(alpha), prints integer value of alpha
	add $a0,$s4,$zero
	syscall
	
	addi $v0, $zero,4		# print_str(SPACE), prints a space in between the integers
	la $a0,SPACE
	syscall
	
	addi $v0, $zero,1		# print_str(bravo), prints integer value of bravo
	add $a0,$s5,$zero
	syscall
	
	addi $v0, $zero,4		# print_str(SPACE), prints a space between integers
	la $a0,SPACE
	syscall
	
	addi $v0, $zero,1		# print_int(charlie), prints integer value of charlie
	add $a0,$s6,$zero
	syscall
	
	addi $v0, $zero,4		# print_str(NEWLINE), prints a newline to keep any future prints on a new line
	la $a0,NEWLINE
	syscall
	
COMPARE:
	beq $s1,$zero, SWAP		# checking if compare is 1, if not skip method
	
	slt $t0, $s5,$s6
	beq $t0,$zero, IFGREATER	# if alpha is greater than bravo go to the IFGREATER section

	addi $v0, $zero,4		# print_str(LESS) if the value of bravo is less than charlie
	la $a0,LESS			
	syscall
	addi $v0, $zero,4		# print_str(NEWLINE) prints a newline if we determined bravo is less than charlie
	la $a0,NEWLINE
	syscall
	j SWAP				# jumps to swap to move onto the next method
	
	IFGREATER:
		beq $s5,$s6, IFEQUAL
		addi $v0, $zero,4	# print_str(MORE) if the value of bravo is less than charlie
		la $a0,MORE			
		syscall
		addi $v0, $zero,4	# print_str(NEWLINE) if we have determined the value of bravo is more than that of charlie
		la $a0,NEWLINE
		syscall
		j SWAP			# jumps to swap if we are done and have determined the relationship between bravo and charlie
	
	IFEQUAL:
		addi $v0, $zero,4	# print_str(LESS) if the value of bravo is less than charlie
		la $a0,EQUAL			
		syscall
		addi $v0, $zero,4	# print_str(NEWLINE) prints a newline if we determined bravo is equal to charlie
		la $a0,NEWLINE
		syscall

SWAP:
	beq $s2,$zero, PRINT		# checking if swap is 1, if not skip method
	
	la  $t0, alpha			# reinitializing alpha
	lw  $s4, 0($t0)
	la  $t1, bravo			# reinitializing bravo
	lw  $s5, 0($t1)
	la  $t2, charlie		# reinitializing charlie
	lw  $s6, 0($t2)
	la  $t3, delta			# reinitializing delta
	lw  $s7, 0($t3)
	
	la  $t0, alpha			# loading the addresse for alpha into a temp registers
	la  $t1, bravo			# loading the addresse for bravo into a temp registers
	la  $t2, charlie		# loading the addresse for charlie into a temp registers
	la  $t3, delta			# loading the addresse for delta into a temp registers
	
	sw  $s5, 0($t0)			# changing the value at the address for alpha to bravo
	sw  $s4, 0($t1)			# changing the value at the address for bravo to alpha
	sw  $s7, 0($t2)			# changing the value at the address for charlie to delta
	sw  $s6, 0($t3)			# changing the value at the address for delta to charlie
	
	addi $t0,$s4,0			# making sure the register for all of the values is updated
	addi $s4,$s5,0
	addi $s5,$t0,0			# making sure the register for all of the values is updated
	addi $t0,$s6,0
	addi $s6,$s7,0			# making sure the register for all of the values is updated
	addi $s7,$t0,0

PRINT:
	beq $s3,$zero, DONE	# checking if print is 1, if not skip method
	
	la  $t0, alpha		# reinitializing alpha
	lw  $s4, 0($t0)
	la  $t0, bravo		# reinitializing bravo
	lw  $s5, 0($t0)
	la  $t0, charlie	# reinitializing charlie
	lw  $s6, 0($t0)
	la  $t0, delta		# reinitializing delta
	lw  $s7, 0($t0)
	
	addi $v0, $zero,4	# print_str(CURVALUES), prints string "Cur Values: "
	la $a0,CURVALUES
	syscall
	
	addi $v0, $zero,1	# print_int(alpha), prints the integer value of alpha
	add $a0,$s4,$zero
	syscall
	
	addi $v0, $zero,4	# print_str(SPACE), prints a space between integers
	la $a0,SPACE
	syscall
	
	addi $v0, $zero,1	# print_int(bravo), prints integer value of bravo
	add $a0,$s5,$zero
	syscall
	
	addi $v0, $zero,4	# print_str(SPACE), prints a space between integers
	la $a0,SPACE
	syscall
	
	addi $v0, $zero,1	# print_int(charlie), prints integer value charlie
	add $a0,$s6,$zero
	syscall
	
	addi $v0, $zero,4	# print_str(SPACE), prints a space between integers
	la $a0,SPACE
	syscall
	
	addi $v0, $zero,1	# print_int(delta), prints integer value delta
	add $a0,$s7,$zero
	syscall
	
	addi $v0, $zero,4	# print_str(NEWLINE), prints a newline when completed
	la $a0,NEWLINE
	syscall

DONE:
	lw $ra, 4($sp) 		# get return address from stack
	lw $fp, 0($sp) 		# restore the caller’s frame pointer
	addiu $sp, $sp, 24 	# restore the caller’s stack pointer
	jr $ra 			# return to caller’s code
