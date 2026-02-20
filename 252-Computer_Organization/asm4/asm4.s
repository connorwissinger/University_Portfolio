# asm4.s
# Author: Arsha Wissinger
# This is the code for the asm4 project, implementing functions such as bst_init_node, bst_search, bst_in_order_traversal and more!

.data

SPACE:            	.asciiz " "
NEWLINE:          	.asciiz "\n"


.text

.globl bst_init_node
.globl bst_search
.globl bst_count
.globl bst_in_order_traversal
.globl bst_pre_order_traversal
.globl bst_insert


# This function accepts a pointer to a BSTNode object (you may assume that it is
# not NULL), and a key. The function initializes the fields of the struct.
# void bst_init_node(BSTNode *node, int key)
# {
# 	node->key = key
# 	node->left = NULL;
# 	node->right = NULL;
# }
bst_init_node:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	sw	$a1, 0($a0)			# *Node = key
	sw	$zero, 4($a0)			# *Node.left = null
	sw	$zero, 8($a0)			# *Node.right = null
	
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code

# This function takes a pointer to the root of a tree (which might be NULL, meaning
# that the tree is empty), and searches the tree for the key specified. If it finds the
# key, it returns the node which contains that key; if it doesn’t, then it returns
# NULL.
# BSTNode *bst_search(BSTNode *node, int key)
# {
# 	BSTNode *cur = node;
# 	while (cur != NULL)
# 	{
# 		if (cur->key == key)
# 			return cur;
# 		if (key < cur->key)
# 			cur = cur->left;
# 		else
# 			cur = cur->right;
# 	}
# 	return NULL;
# }
bst_search:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	addi 	$t2, $a0, 0			# $t2 = node	
bst_while:
	beq	$t2, $zero, bst_while_notFound	# if cur == null
	
	lw 	$t1, 0($t2)			# $t1 = cur.left.val
	beq	$t1, $a1, bst_while_found	# if cur->key == key
	
	slt	$t0, $a1, $t1			# $t0 = key < cur.key
	beq 	$t0, $zero, bst_while_else	# if !(key < cur.key), go to next if
	lw 	$t2, 4($t2)			# *cur = *cur.left
	j 	bst_while
bst_while_else:	
	lw 	$t2, 8($t2)			# *cur = *cur.right
	j 	bst_while
bst_while_notFound:
	addi 	$v0, $zero, 0			# return null
	j 	bst_while_done
bst_while_found:	
	addi 	$v0, $t2, 0			# return cur
bst_while_done:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code


# This function counts the number of nodes in a tree. If the tree given is empty,
# then this must return 0.
# int bst_count(BSTNode *node)
# {
# 	if (node == NULL)
# 		return 0;
# 	return bst_count(node->left) + 1 + bst_count(node->right);
# }
bst_count:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	sw      $a0, 8($sp) 			# save node param
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	bne	$a0, $zero, bst_search_found	# if cur == null
	addi 	$v0, $zero, 0			# return 0;
	j 	bst_search_done
bst_search_found:
	addiu   $sp, $sp, -4 			# allocate stack space
	sw      $s0, 0($sp) 			# save $s0

	lw 	$a0, 4($a0)			# node = node->left
	jal 	bst_count	
	
	lw 	$a0, 12($sp)			# restore 
	addi 	$s0, $v0, 1			# count += 1
	
	lw 	$t2, 8($a0)			# node = node->right
	addi 	$a0, $t2, 0			# $a0 = node->right
	jal 	bst_count
	
	add 	$v0, $s0, $v0			# v0 = s0 + v0 (updating count)
	
	lw      $s0, 0($sp) 			# load $s0
	addiu   $sp, $sp, 4 			# free stack space
bst_search_done:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code


# void bst_in_order_traversal(BSTNode *node)
# {
# 	if (node == NULL)
# 		return;
# 	bst_in_order_traversal(node->left);
# 	printf("%d\n", node->key);
# 	bst_in_order_traversal(node->right);
# }
bst_in_order_traversal:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	sw      $a0, 8($sp) 			# save node param
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	beq	$a0, $zero, bst_in_order_done	# if cur == null
	
	lw 	$a0, 4($a0)			# $a0 = node->left
	jal 	bst_in_order_traversal
	
	lw 	$a0, 8($sp)			# restore a0 from the stack
	
	lw 	$t0, 0($a0)			# $t0 = node->key
	addi    $v0, $zero,1			# print_int(node->key)
	add     $a0,$t0,$zero
	syscall
	
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0,NEWLINE
	syscall
	
	lw 	$a0, 8($sp)			# restore a0 from stack
	lw 	$a0, 8($a0)			# $a0 = node->right
	jal 	bst_in_order_traversal
bst_in_order_done:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code


# void bst_pre_order_traversal(BSTNode *node)
# {
# 	if (node == NULL)
# 		return;
#	printf("%d\n", node->key);
# 	bst_in_order_traversal(node->left);
# 	bst_in_order_traversal(node->right);
# }
bst_pre_order_traversal:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	sw      $a0, 8($sp) 			# save node param
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	beq	$a0, $zero, bst_pre_order_done	# if cur == null
	
	lw 	$t0, 0($a0)			# $t0 = node->key
	addi    $v0, $zero,1			# print_int(node->key)
	add     $a0,$t0,$zero
	syscall
	
	addi    $v0, $zero,4			# print_str(NEWLINE), prints string "\n"
	la      $a0, NEWLINE
	syscall
	
	lw 	$a0, 8($sp)			# restore $a0 from the stack
	lw 	$a0, 4($a0)			# $a0 = node->left
	jal 	bst_pre_order_traversal
	
	lw 	$a0, 8($sp)			# restore $a0 from the stack
	lw 	$a0, 8($a0)			# $a0 = node->right
	jal 	bst_pre_order_traversal
bst_pre_order_done:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code


# This function inserts a new node into a BST. Since we haven’t implemented dynamic memory allocation in assembly, you will not allocate a new node; instead,
# I have provided a pre-allocated node for you.
# The function is passed two pointers. The first represents the “old” tree; if
# it is NULL, then the tree is empty. The second pointer is a new node; you may
# assume that it is never NULL, that it has no children, and that it’s not part of
# any other tree.
# The function must return the root of the tree, after the insertion has been
# performed. Often, this will be the same as the old root; however, if the old tree
# was empty, then this will be the new node (since it’s now the root of a tree).
# BSTNode *bst_insert(BSTNode *root, BSTNode *newNode)
# {
# 	if (root == NULL)
# 		return newNode;
# 	if (newNode->key < root->key)
# 		root->left = bst_insert(root->left, newNode);
# 	else
# 		root->right = bst_insert(root->right, newNode);
# 	return root;
# }
bst_insert:
	addiu   $sp, $sp, -24 			# allocate stack space -- default of 24 here
	sw      $fp, 0($sp) 			# save caller’s frame pointer
	sw      $ra, 4($sp) 			# save return address
	sw 	$a0, 8($sp)			# store node to stack
	sw 	$a1, 12($sp)			# store newNode to stack
	addiu   $fp, $sp, 20 			# setup main’s frame pointer

	bne	$a0, $zero, bst_insert_greater	# if root == null
	addi 	$v0, $a1, 0			# return newNode 
	j 	bst_insert_done
bst_insert_greater:
	lw 	$t0, 0($a0)			# $t0 = root->key
	lw 	$t1, 0($a1)			# $t1 = newNode->key
	slt 	$t3, $t0,$t1			# $t3 = $t0 > $t1
	bne 	$t3, $zero, bst_insert_less  
	
	lw 	$a0, 4($a0)			# $a0 = node->left
	jal 	bst_insert
	
	lw 	$a0, 8($sp)			# restore a0 from the stack
	sw 	$v0, 4($a0)			# node->left = bst_insert(root->left, newNode)
	
	lw 	$a0, 8($sp)			# restore a0 from the stack
	addi 	$v0, $a0, 0			# return root;
	j	bst_insert_done
bst_insert_less:
	lw 	$a0, 8($sp)			# restore a0 from the stack
	lw 	$a0, 8($a0)			# $a0 = node->right
	jal 	bst_insert
	
	lw 	$a0, 8($sp)			# restore a0 from the stack
	sw 	$v0, 8($a0)			# node->left = bst_insert(root->left, newNode)	
	
	lw 	$a0, 8($sp)			# restore a0 from the stack
	addi 	$v0, $a0, 0			# return root;
bst_insert_done:
	lw      $ra, 4($sp) 			# get return address from stack
	lw      $fp, 0($sp) 			# restore the caller’s frame pointer
	addiu   $sp, $sp, 24 			# restore the caller’s stack pointer
	jr      $ra 				# return to caller’s code

