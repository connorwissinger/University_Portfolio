/* Implementation of a 32-bit adder in C.
 *
 * Author: Arsha Wissinger
 */

#include "sim1.h"

void execute_add(Sim1Data *obj)
{
	int aNeg;
	int bNeg;
	int sNeg;
	aNeg = (obj -> a>>31) & 0x1;
	bNeg = (obj -> b>>31) & 0x1;
	int a = obj -> a;
	int b = obj -> b;
	int one = 1;
	// checks to see if a and b are negative
	if (aNeg == 1){
		obj -> aNonNeg = 0;
	} else {
		obj -> aNonNeg = 1;
	}
	if (bNeg == 1){
		obj -> bNonNeg = 0;
	} else {
		obj -> bNonNeg = 1;
	}
	int carry = 0;
	int sumBit;
	if (obj -> isSubtraction == 1){
		// This negates B if there is subtraction
		int tempB;
		for (int i=0;i<32;i++){
			int newBit;
			int invBit;
			newBit = (obj -> b>>i) & 0x1;
			if (newBit == 1){
				invBit = 0;
			} else {
				invBit = 1;
			}
			tempB = tempB | (invBit << i);
		}
		// Adding one to complete bitwise negation
		int tempAns;
		int tempBit;
		int tempCarry;
		for (int i=0;i<32;i++){
			int tempABit = (tempB>>i) & 0x1;
			int tempBBit = (one>>i) & 0x1;
			if (tempABit == 0 && tempBBit == 0){
				if (tempCarry == 0){
					tempBit = 0;
					tempCarry = 0;
				} else {
					tempBit = 1;
					tempCarry = 0;
				}
			} else if (tempABit ==1 && tempBBit==1){
				if (tempCarry == 0){
					tempBit = 0;
					tempCarry = 1;
				} else {
					tempBit = 1;
					tempCarry = 1;
				}
			} else if (tempABit == 1 || tempBBit == 1){
				if (tempCarry == 0){
					tempBit = 1;
					tempCarry = 0;
				} else {
					tempBit = 0;
					tempCarry = 1;
				}
			}
			tempAns = tempAns | (tempBit << i);
		}
		b = tempAns;
	}
	// adding the two numbers together with lots of 
	// if else loops, while getting caryOut and overflow
	for (int i=0;i<32;i++){
		int aBit = (a>>i) & 0x1;
		int bBit = (b>>i) & 0x1;
		if (aBit == 0 && bBit == 0){
			if (carry == 0){
				sumBit = 0;
				carry = 0;
				if (i == 31){
					obj -> carryOut = 0;
					obj -> overflow = 0;
				}
			} else {
				sumBit = 1;
				carry = 0;
				if (i == 31){
					obj -> carryOut = 0;
					obj -> overflow = 1;
				}
			}
		} else if (aBit ==1 && bBit==1){
			if (carry == 0){
				sumBit = 0;
				carry = 1;
				if (i == 31){
					obj -> carryOut = 1;
					obj -> overflow = 1;
				}
			} else {
				sumBit = 1;
				carry = 1;
				if (i == 31){
					obj -> carryOut = 1;
					obj -> overflow = 0;
				}
			}
		} else if (aBit == 1 || bBit == 1){
			if (carry == 0){
				sumBit = 1;
				carry = 0;
				if (i == 31){
					obj -> carryOut = 0;
					obj -> overflow = 0;
				}
			} else {
				sumBit = 0;
				carry = 1;
				if (i == 31){
					obj -> carryOut = 1;
					obj -> overflow = 0;
				}
			}
		}
		// adding sumBit to sum
		obj -> sum = obj -> sum | (sumBit << i);
	}
	// checking to see if sum is negative
	sNeg = obj -> sum>>31 & 0x1;
	if (sNeg == 1){
		obj -> sumNonNeg = 0;
	} else {
		obj -> sumNonNeg = 1;
	}
}
