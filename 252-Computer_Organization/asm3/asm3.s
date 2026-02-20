# asm3.s
# Author: Arsha Wissinger
# This is the code for the asm3 project, implementing functions such as Collatz, find the %, and a tree of letters

.data

SPACE:            	.asciiz " "
NEWLINE:          	.asciiz "\n"
COLLATZ_PRINT_ONE: 	.asciiz "collatz("
COLLATZ_PRINT_TWO: 	.asciiz ") completed after "
COLLATZ_PRINT_THREE: 	.asciiz " calls to collatz_line()."



.text

.globl collatz_line
.globl collatz
.globl percentSearch
.globl letterTree

# collatz_line function
# int collatz_line(int val)
# {
#	if (val % 2 == 1) // is the value odd?
#	{
#		printf("%d\n", val);
#		return val;
#	}
#	printf("%d", val);
#	int cur = val;
#	while (cur % 2 == 0)
#	{
#		cur /= 2;
#		printf(" %d", cur);
#	}
#	printf("\n");
#	return cur;
#	}
collatz_line:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	addi 	$t6,$a0,0			# setting $t6 to $a0 param

	andi 	$t4,$a0,1			# and-masking all values besides LSB
	beq 	$t4,$zero, collatz_line_next	# if t0 is even skip the first half
	
	addi    $v0, $zero,1			# print_int(val), prints the integer value of val
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	
	addi 	$a0,$t6,0			# restoring $a0 to its normal value
	
	addi 	$v0,$a0,0			# return $v0
	j 	collatz_line_return
	
collatz_line_next:
	addi 	$t3,$v0,0			# saving v0
	addi    $v0, $zero,1			# print_int(val), prints the integer value of val
	add     $a0,$a0,$zero
	syscall
	
	addi 	$v0,$t3,0			# restoring v0
	addi 	$a0,$t6,0			# restoring $a0 to its normal value
		
	addi 	$t0,$a0,0			# $t0 = val
	
collatz_line_while:
	andi 	$t1,$t0,1			# $t1 = and masked version of cur
	bne	$t1,$zero,collatz_line_done
	
	srl 	$t0,$t0,1
	
	addi    $v0, $zero,4			# print_str(SPACE), prints string " "
	la      $a0,SPACE
	syscall
	addi    $v0, $zero,1			# print_int(val), prints the integer value of val
	add     $a0,$t0,$zero
	syscall
	
	addi 	$a0,$t6,0			# restoring $a0 to its normal value
	
	j 	collatz_line_while
	
collatz_line_done:
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	
	addi 	$a0,$t6,0			# restoring $a0 to its normal value
	addi 	$v0,$t0,0			# return cur
	
collatz_line_return:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code
	


# collatz function
# void collatz(int val)
# {
#	int cur = val;
#	int calls = 0;
#	cur = collatz_line(cur);
#	while (cur != 1)
#	{
#		cur = 3*cur+1;
#		cur = collatz_line(cur);
#		calls++;
#	}
#	printf("collatz(%d) completed after %d calls to collatz_line().\n", val, calls);
#	printf("\n");
#	}
collatz:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	addi 	$t6,$a0,0			# $t6 = a0

	addi 	$t0,$a0,0			# cur = val
	addi 	$t1,$zero,0			# count = 0
	
	jal   	collatz_line			# cur = collatz_line(cur)
	addi 	$t0,$v0,0			# $t0 = cur = val
	
	addi 	$t2,$zero,1			# $t2 = 1
	addi 	$t3,$zero,3			# $t3 = 3
	
collatz_while:
	beq 	$t0,$t2,collatz_while_done
	
	mult 	$t0,$t3				# s0 * 3
	mflo 	$t0
	addi 	$t0,$t0,1			# cur = 3(cur) + 1
	
	addiu 	$sp,$sp,-16			# increasing stack pointer for more space
	sw 	$t1, 12($sp)			# storing t1 on the stack
	sw 	$t2, 8($sp)			# storing t2 on the stack
	sw 	$t3, 4($sp)			# storing t3 on the stack
	sw 	$t6, 0($sp)			# storing t6 on the stack
	
	addi 	$a0,$t0,0			# setting collatz line param to cur
	jal 	collatz_line			
	addi 	$t0,$v0,0			# setting cur = collatz_line(cur)
	
	lw 	$t6, 0($sp)			# recovering t6
	lw 	$t3, 4($sp)			# recovering t0
	lw 	$t2, 8($sp)			# recovering t1
	lw 	$t1, 12($sp)			# recovering t2
	addiu 	$sp,$sp,16			# decreasing stack pointer to normal
	
	addi	$t1,$t1,1			# count += 1
	j 	collatz_while
	
collatz_while_done:

	addi    $v0, $zero,4			# print_str(COLLATZ_PRINT_ONE), prints string "collatz("
	la      $a0,COLLATZ_PRINT_ONE
	syscall
	addi    $v0, $zero,1			# print_int(val), prints the integer value of val
	add     $a0,$t6,$zero
	syscall
	addi    $v0, $zero,4			# print_str(COLLATZ_PRINT_TWO), prints string ") completed after  "
	la      $a0,COLLATZ_PRINT_TWO
	syscall
	addi    $v0, $zero,1			# print_int(calls), prints the integer value of calls
	add     $a0,$t1,$zero
	syscall
	addi    $v0, $zero,4			# print_str(COLLATZ_PRINT_THREE), prints string " calls to collatz_line()."
	la      $a0,COLLATZ_PRINT_THREE
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	
	addi 	$a0,$t6,0			# restoring $a0 to its normal value

collatz_return:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code
	
	
	
# percentSearch function	
# for (int i=0;i<str.length();i++){
# 	if str[i] == '%'
#		return i;
# }
# return -1
percentSearch:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	addi 	$t0,$zero,0			# $t0 = count
	addi 	$t2,$zero,0			# $t2 = word offset
	addi 	$t3,$zero,'%'			# $t3 = "%"
	
percentSearch_loop:
	add 	$t1, $t2,$a0			# adding the offset and adress
	lb 	$t1, 0($t1)			# get the byte at the given offset
	addi 	$t2, $t2, 1			# offset += 1
	beq 	$t1,$t3,percentSearch_done_r	# go to done if percent is found
	beq 	$t1,$zero,percentSearch_done_w	# go to done if null terminator is found
	addi 	$t0,$t0,1			# increment the count
	j 	percentSearch_loop

percentSearch_done_r:
	addi 	$v0,$t0,0			# return the correct value
	j 	percentSearch_return	
	
percentSearch_done_w:
	addi 	$v0,$zero,-1			# return -1 if it is not found
	j 	percentSearch_return

percentSearch_return:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code



# letterTree function
# int letterTree(int step)
# {
# 	int count = 0;
# 	int pos = 0;
# 	while (1) // we’ll break out manually, when required
# 	{
# 		char c = getNextLetter(pos);
# 		if (c == ’\0’) // this is literally *ZERO*
# 			break;
# 		for (int i=0; i<=count; i++)
# 			printf("%c", c); // use syscall 11
# 		printf("\n");
# 		count++;
# 		pos += step;
# 	}
# 	return pos;
# }
letterTree:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	addi 	$t0, $zero,0			# $t0 = count = 0
	addi 	$t1, $zero,0			# $t1 = pos = 0
	addi 	$t3, $zero,'\0'			# $t3 = 0
	addi 	$t6, $a0,0			# $t6 = $a0
	
letterTree_loop:	

	addiu 	$sp,$sp,-16			# increasing stack pointer for more space
	sw 	$t0, 12($sp)			# storing t1 on the stack
	sw 	$t1, 8($sp)			# storing t2 on the stack
	sw 	$t3, 4($sp)			# storing t3 on the stack
	sw 	$t6, 0($sp)			# storing t6 on the stack

	addi  	$a0, $t1, 0			# set the input for getNextLetter to pos
	jal 	getNextLetter
	addi 	$t2,$v0,0			# set t2 to the output from that function
	addi 	$a0,$t6,0			# restoring $a0 to its normal value
	
	lw 	$t6, 0($sp)			# recovering t6
	lw 	$t3, 4($sp)			# recovering t0
	lw 	$t1, 8($sp)			# recovering t1
	lw 	$t0, 12($sp)			# recovering t2
	addiu 	$sp,$sp,16			# decreasing stack pointer to normal
	
	beq	$t2,$t3,letterTree_loop_done	# set if t2 == t3, (if the char is blank space) return
	
	addi 	$t5,$zero,0			# initialize loop index
	
letterTree_insideLoop:	
	slt 	$t4, $t0,$t5	
	bne  	$t4,$zero,letterTree_done
	
	addi    $v0, $zero,11			# print(c), prints the character c
	add     $a0,$t2,$zero
	syscall
	addi 	$a0,$t6,0			# restoring $a0 to its normal value

	addi 	$t5,$t5,1			# increment the loop index
	j 	letterTree_insideLoop
letterTree_done:
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	addi 	$a0,$t6,0			# restoring $a0 to its normal value
	
	addi 	$t0,$t0,1			# increment t0 by 1
	add	$t1,$t1,$a0			# add a0 to the position
	
	j 	letterTree_loop		
letterTree_loop_done:	
	addi	$v0,$t1,0			# return the position
	
letterTree_return:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code





