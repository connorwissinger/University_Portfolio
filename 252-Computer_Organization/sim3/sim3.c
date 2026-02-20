/* This is my sim3 milestone 1 project. This file implements the functions extract_instructionFields,
 * and fill_CPUControl
 *
 * Author: Arsha Wissinger
 */

#include "sim3.h"


/*
Read the proper word out of instruction memory, given the current
Program Counter. Return the value
*/
WORD getInstruction(WORD curPC, WORD *instructionMemory)
{
	WORD temp = (WORD) instructionMemory[curPC/4];
	return temp;
}

/*
Reads the proper word out of instruction memory, given the current
Program Counter. Return the value. Remember that the Program Counter
gives the address of the current instruction in bytes but that this is an array
of words.
*/
void extract_instructionFields(WORD instruction, InstructionFields *fieldsOut)
{
	// initializing all InstructionField values
	fieldsOut -> opcode = (instruction >> 26) & 0x3F;
	fieldsOut -> rs = (instruction >> 21) & 0x1F;
	fieldsOut -> rt = (instruction >> 16) & 0x1F;
	fieldsOut -> rd = (instruction >> 11) & 0x1F;
	fieldsOut -> shamt = (instruction >> 6) & 0x1F;
	fieldsOut -> funct = instruction & 0x3F;
	fieldsOut -> imm16 = instruction & 0xFFFF;
	// imm32 uses signExtend16to32 function which sign extends a 16bit integer
	fieldsOut -> imm32 = signExtend16to32(instruction & 0xFFFF);
	fieldsOut -> address = instruction & 0x3FFFFFF;
}	

/*
Reads the function fields (out of an InstructionFields struct), 
decode the opcode an funct fields, and set all of the control bits that are required.
The first parameter is an in parameter: it is the InstructionFields struct
that you filled in, in the previous function. The second is a CPUControl* Read
the opcode and funct from the Fields struct, and then set all of the correct
controls in the Control struct.
This function returns 1 if the instruction is recognized, and 0 if the opcode
or funct is invalid.
*/
int  fill_CPUControl(InstructionFields *fields, CPUControl *controlOut)
{
	if (fields -> opcode == 0x00) 			// r-format instruction
	{
		if (fields -> funct == 0x20)			// add instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 2;
			controlOut -> ALU.bNegate = 0;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x21)			// addu instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 2;
			controlOut -> ALU.bNegate = 0;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x22)			// sub instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 2;
			controlOut -> ALU.bNegate = 1;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x23)			// subu instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 2;
			controlOut -> ALU.bNegate = 1;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x24)			// and instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 0;
			controlOut -> ALU.bNegate = 0;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x25)			// or instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 1;
			controlOut -> ALU.bNegate = 0;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x26)			// xor instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 4;
			controlOut -> ALU.bNegate = 0;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x2a)			// slt instruction
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 3;
			controlOut -> ALU.bNegate = 1;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
		if (fields -> funct == 0x0)			// sll instruction*
		{
			controlOut -> ALUsrc = 0;
			controlOut -> ALU.op = 0;
			controlOut -> ALU.bNegate = 1;
			controlOut -> memRead = 0;
			controlOut -> memWrite = 0;
			controlOut -> memToReg = 0;
			controlOut -> regDst = 1;
			controlOut -> regWrite = 1;
			controlOut -> branch = 0;
			controlOut -> jump = 0;
			return 1;
		}
	}
	if (fields -> opcode == 0x05)			// bne instruction*
	{
		controlOut -> ALUsrc = 0;
		controlOut -> ALU.op = 2;
		controlOut -> ALU.bNegate = 1;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 0;
		controlOut -> branch = 1;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x0c)			// andi instruction*
	{
		controlOut -> ALUsrc = 1;
		controlOut -> ALU.op = 0;
		controlOut -> ALU.bNegate = 0;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 1;
		controlOut -> regWrite = 1;
		controlOut -> branch = 0;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x02) 			// j instruction
	{
		controlOut -> ALUsrc = 0;
		controlOut -> ALU.op = 0;
		controlOut -> ALU.bNegate = 0;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 0;
		controlOut -> branch = 0;
		controlOut -> jump = 1;
		return 1;
	}
	if (fields -> opcode == 0x04) 			// beq instruction
	{
		controlOut -> ALUsrc = 0;
		controlOut -> ALU.op = 2;
		controlOut -> ALU.bNegate = 1;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 0;
		controlOut -> branch = 1;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x08) 			// addi instruction
	{
		controlOut -> ALUsrc = 1;
		controlOut -> ALU.op = 2;
		controlOut -> ALU.bNegate = 0;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 1;
		controlOut -> branch = 0;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x09) 			// addiu instruction
	{
		controlOut -> ALUsrc = 1;
		controlOut -> ALU.op = 2;
		controlOut -> ALU.bNegate = 0;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 1;
		controlOut -> branch = 0;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x0a) 			// slti instruction
	{
		controlOut -> ALUsrc = 1;
		controlOut -> ALU.op = 3;
		controlOut -> ALU.bNegate = 1;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 1;
		controlOut -> branch = 0;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x23)			// lw instruction
	{
		controlOut -> ALUsrc = 1;
		controlOut -> ALU.op = 2;
		controlOut -> ALU.bNegate = 0;
		controlOut -> memRead = 1;
		controlOut -> memWrite = 0;
		controlOut -> memToReg = 1;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 1;
		controlOut -> branch = 0;
		controlOut -> jump = 0;
		return 1;
	}
	if (fields -> opcode == 0x2b) 			// sw instruction
	{
		controlOut -> ALUsrc = 1;
		controlOut -> ALU.op = 2;
		controlOut -> ALU.bNegate = 0;
		controlOut -> memRead = 0;
		controlOut -> memWrite = 1;
		controlOut -> memToReg = 0;
		controlOut -> regDst = 0;
		controlOut -> regWrite = 0;
		controlOut -> branch = 0;
		controlOut -> jump = 0;
		return 1;
	}
	// returns 0 if opcode was either invalid or not found
	return 0;
}

/*
There are two of these functions, one for each of the ALU inputs. These function
have several input parameters:
 The CPUControl for this instruction
 The InstructionFields for this instruction
 The value of the two registers read from the register file (based on the rs,rt fields you set in InstructionFields)
*/
WORD getALUinput1(CPUControl *controlIn, InstructionFields *fieldsIn, WORD rsVal, WORD rtVal, WORD reg32, WORD reg33,WORD oldPC)
{
	// we will always be returning rsVal as our first param
	return rsVal;
}

/*
There are two of these functions, one for each of the ALU inputs. These function
have several input parameters:
 The CPUControl for this instruction
 The InstructionFields for this instruction
 The value of the two registers read from the register file (based on the rs,rt fields you set in InstructionFields)
*/
WORD getALUinput2(CPUControl *controlIn,InstructionFields *fieldsIn, WORD rsVal, WORD rtVal, WORD reg32, WORD reg33, WORD oldPC)
{
	// if its an I type instruction return the 32bit extended int otherwise return the rtVal
	if (controlIn -> ALUsrc == 0){
		return rtVal;
	} else {
		return fieldsIn -> imm32;
	}
}

/*
This function implements the ALU. Remember, we’ve removed the limitations - so I fully expect you to use the C addition and subtraction operators
(or anything else that might be handy). However, you must choose what you
do only by reading the various control fields in the CPUControl struct. (You
will notice that you don’t have access to the instruction itself in this function!)
The second and third parameters are the ALU inputs 1 and 2 (see the functions above).
The fourth parameter is an out parameter: set all of its fields, every time
that this function is called!
*/
void execute_ALU(CPUControl *controlIn, WORD input1, WORD input2, ALUResult *aluResultOut)
{
	if (controlIn -> ALU.op == 0){
		if (controlIn->ALU.bNegate == 1){
			aluResultOut -> result = input1 << input2;							// sll instruction*
		} else {
			aluResultOut -> result = input1 & input2;							// and instruction*
		}
		if (aluResultOut -> result == 0){
			aluResultOut -> zero = 1;
		}
	}
	if (controlIn -> ALU.op == 1){
		aluResultOut -> result = input1 | input2;								// or instruction
		if (aluResultOut -> result == 0){
			aluResultOut -> zero = 1;
		}
	}
	if (controlIn -> ALU.op == 2){
		if (controlIn -> ALU.bNegate == 1){
			aluResultOut -> result = input1 - input2;							// sub instruction
			if (aluResultOut -> result == 0){
				aluResultOut -> zero = 1;
			}
		} else {
			aluResultOut -> result = input1 + input2;							// add instruction
			if (aluResultOut -> result == 0){
				aluResultOut -> zero = 1;
			}
		}
	}
	if (controlIn -> ALU.op == 3){												// slt instruction
		if (input1 < input2){
			aluResultOut -> result = 1;											
			if (aluResultOut -> result == 0){
				aluResultOut -> zero = 1;
			}
		} else {
			aluResultOut -> result = 0;
			if (aluResultOut -> result == 0){
				aluResultOut -> zero = 1;
			}
		}
	}
	if (controlIn -> ALU.op == 4){												// xor instruction
		aluResultOut -> result = input1 ^ input2;
		if (aluResultOut -> result == 0){
			aluResultOut -> zero = 1;
		}
	}
	if (controlIn -> ALU.op == 5){												// bne instruction*
		if (input1 != input2){
			aluResultOut -> result = 1;
		} else {
			aluResultOut -> result = 0;
		}
		if (aluResultOut -> result == 0){
			aluResultOut -> zero = 1;
		}
	}
}

/*
This function implements the data memory unit. The first parameter is the
CPU control; check for the memory control bits inside it to see what you need
to do (if anything). Most of the time, you will do nothing - but even in that
case, you must set the output bits (to zero).
The second parameter is the ALUResult struct, which you set in a previous
call to execute ALU(). You must not change anything inside this struct, but
you can read the fields.
The third and fourth parameters are the two registers that were read for
this instruction - based on the rs,rt values you set in the InstructionFields
struct.
The fifth parameter is an array of WORDs, representing the data memory.
(Remember: all memory addresses are given in bytes, but the array is an array
of words.)
The final parameter is an out parameter: it is the “Read data” field, coming
out of the memory unit. If you read a value from memory, then this field must
have that value. If not (if you write, or if you do nothing), then you must set
this to zero.
*/
void execute_MEM(CPUControl *controlIn, ALUResult *aluResultIn, WORD rsVal, WORD rtVal, WORD *memory, MemResult *resultOut)
{
	if (controlIn -> memRead == 1){
		resultOut->readVal = memory[(aluResultIn->result)/4];
	} else {
		resultOut->readVal = 0;
	}
	if (controlIn->memWrite == 1){
		memory[(aluResultIn->result)/4] = rtVal;
	}
}

/*
This function implements the logic which decides what the next PC will be. The
first parameter is the InstructionFields for this instruction, and the second
is the CPUControl. The third is the aluZero output from the ALU. The next
two are the two registers read for this instruction; the fifth is the previous PC.
Return the new PC.
*/
WORD getNextPC(InstructionFields *fields, CPUControl *controlIn, int aluZero, WORD rsVal, WORD rtVal, WORD oldPC)
{
	WORD answer = oldPC;
	if (controlIn->jump == 1){
		answer = answer & 0xF0000000;
		answer += fields->address << 2;
		return answer;
	}
	if (controlIn->branch == 1 && aluZero == 1){
		answer = (answer+0x4) + (4*fields->imm32);
		return answer;
	} else {
		answer+=0x4;
		return answer;
	}
}

/*
This represents the final stage of the processor: writing to a register (if required).
The first parameter is the fields of the instruction, followed by the control bits;
the third and fourth are the results from the ALU and Memory, respectively.
The last parameter is a pointer to the current set of registers, which you
may have to write to.
*/
void execute_updateRegs(InstructionFields *fields, CPUControl *controlIn, ALUResult *aluResultIn, MemResult *memResultIn, WORD *regs)
{
	if (controlIn->regWrite == 1){
		if (controlIn->regDst == 1){
			if (controlIn->memToReg == 0){
				regs[fields->rd] = aluResultIn -> result;
			} else {
				regs[fields->rd] = memResultIn -> readVal;
			}
		} else {
			if (controlIn->memToReg == 0){
				regs[fields->rt] = aluResultIn -> result;
			} else {
				regs[fields->rt] = memResultIn -> readVal;
			}
		}
	}
}
