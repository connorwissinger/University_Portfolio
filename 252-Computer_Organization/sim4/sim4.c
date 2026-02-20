/* This is my sim4 project. This file implements a pipelined cpu processor
 *
 * Author: Arsha Wissinger
 */

#include "sim4.h"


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
This function must return the value which should be delivered to input 1
of the ALU. The first parameter is the current ID/EX register; it also has
pointers to the current EX/MEM and MEM/WB registers.
This function must not modify any of the structs; it just returns a 32-bit
value.
*/
WORD EX_getALUinput1(ID_EX *in, EX_MEM *old_exMem, MEM_WB *old_memWb)
{
	// we will always be returning rsVal as our first param
	return in -> rsVal;
}

/*
There are two of these functions, one for each of the ALU inputs. These function
have several input parameters:
 The CPUControl for this instruction
 The InstructionFields for this instruction
 The value of the two registers read from the register file (based on the rs,rt fields you set in InstructionFields)
*/
WORD EX_getALUinput2(ID_EX *in, EX_MEM *old_exMem, MEM_WB *old_memWb)
{
	// if its an I type instruction return the 32bit extended int otherwise return the rtVal
	if (in -> ALUsrc == 0){
		return in -> rtVal;
	} else {
		return in -> imm32;
	}
}

/*
This function asks if a stall is required. If you need to stall the ID phase,
return 1; if not, then return 0.
The parameters are the Fields of the current instruction, plus the ID/EX
and EX/MEM pipeline registers, for the two instructions ahead. This
function must not modify any of these fields - simply query to determine if a stall is required.
If a stall is required, then the IF phase will also stall; that is, you will see
this instruction repeated on the next clock cycle.
If you don’t recognize the opcode or funct (meaning that this is an invalid
instruction), return 0 from this function.
*/
int IDtoIF_get_stall(InstructionFields *fields, ID_EX  *old_idex, EX_MEM *old_exmem)
{
	if (fields->opcode != 0x0 || fields->opcode != 0x1 || fields->opcode != 0x2 || fields->opcode != 0x3 || fields->opcode != 0x4 || fields->opcode != 0x5){
		return 0;
	} else {
		return 1;
	}
}

/*
This asks the ID phase if the current instruction (in ID) needs to perform
a branch/jump. The parameters are the Fields for this instruction, along
with the rsVal and rtVal for this instruction.
If you return 0, then the PC will advance as normal. (If you ask for a
stall, then you must also return this branchControl value.)
If you return 1, then the PC will jump to the (relative) branch destination
- see calc branchAddr().
If you return 2, then the PC will jump to the (absolute) jump destination
- see calc jumpAddr().
If you return 3, then the PC will jump to rsVal. (You will not need to use
this feature unless you decide to add support for JR, just for fun.)
If you don’t recognize the opcode or funct (meaning that this is an invalid
instruction), return 0 from this function.
*/
int IDtoIF_get_branchControl(InstructionFields *fields, WORD rsVal, WORD rtVal)
{
	if (fields->opcode == 0x0 || fields->opcode == 0x1 || fields->opcode == 0x3 || fields->opcode == 0x4 || fields->opcode == 0x5){
		return 0;
	} else if (fields->opcode == 0x2) {
		return 2;
	} else {
		return 3;
	}
}

/*
This asks you to calculate the address that you would jump to if you
perform a conditional branch (BEQ,BNE). This function should model a
simple branch adder in hardware - and thus, it will calculate this value
on every clock cycle, and for every instruction - even if there is no
possible way that it might be used.
Essentially, this is one of 4 inputs to a MUX - where the MUX is controlled by the branchControl value above. (My code in the IF phase will
implement this MUX.)
*/
WORD calc_branchAddr(WORD pcPlus4, InstructionFields *fields)
{
	return fields->address;
}

/*
This asks you to calculate the address that you would jump to if you
perform an unconditional branch (J4).
As with calc branchAddr(), this must calculate this value on every clock
cycle, and for every instruction - even if there is no possible way that it
might be used.
*/
WORD calc_jumpAddr  (WORD pcPlus4, InstructionFields *fields)
{
	return fields->address << 4;
}

/*
This function implements the core of the ID phase. Its first parameter is
the stall setting (exactly what you returned from IDtoIF get stall()).
The next is the Fields for this instruction, followed by the rsVal and rtVal;
last is a pointer to the (new) ID/EX pipeline register.
Decode the opcode and funct, and set all of the fields of the ID EX struct.
(I don’t define how you might use the extra* fields.)
As in Sim 3, you will return 1 if you recognize the opcode/funct; return 0
if it is an invalid instruction.
*/
int execute_ID(int IDstall, InstructionFields *fieldsIn, WORD pcPlus4, WORD rsVal, WORD rtVal, ID_EX *new_idex)
{
	if (fieldsIn -> opcode == 0x00) 			// r-format instruction
	{
		if (fieldsIn -> funct == 0x20)			// add instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x21)			// addu instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x22)			// sub instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x23)			// subu instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x24)			// and instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x25)			// or instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x26)			// xor instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		}
		if (fieldsIn -> funct == 0x2a)			// slt instruction
		{
			rsVal = fieldsIn->rs;
			rtVal = fieldsIn->rt;
			return 1;
		} else {								// NOP instruction
			rsVal = 0;
			rtVal = 0;
			return 1;
		}
	}
	if (fieldsIn -> opcode == 0x05)			// bne instruction*
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->address;
		return 1;
	}
	if (fieldsIn -> opcode == 0x0c)			// andi instruction*
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->imm32;
		return 1;
	}
	if (fieldsIn -> opcode == 0x02) 			// j instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->address;
		return 1;
	}
	if (fieldsIn -> opcode == 0x04) 			// beq instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->address;
		return 1;
	}
	if (fieldsIn -> opcode == 0x08) 			// addi instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->imm32;
		return 1;
	}
	if (fieldsIn -> opcode == 0x09) 			// addiu instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->imm32;
		return 1;
	}
	if (fieldsIn -> opcode == 0x0a) 			// slti instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->imm32;
		return 1;
	}
	if (fieldsIn -> opcode == 0x23)			// lw instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->address;
		return 1;
	}
	if (fieldsIn -> opcode == 0x2b) 			// sw instruction
	{
		rsVal = fieldsIn->rs;
		rtVal = fieldsIn->address;
		return 1;
	}
	// returns 0 if opcode was either invalid or not found
	return 0;
}

/*
This function implements the core of the EX phase. It has a pointer to the
ID/EX pipeline register (which it must not modify), the two input values
(see above), and a pointer to the EX/MEM pipeline register (which it
must fill).
This phase must choose between the two possible destination registers
(rt,rd); store the chosen register into writeReg (a 5-bit field). Notice
that the regWrite control (1 bit) indicates whether we will write to a
register, and writeReg (5 bits) indicates which we will write to.
*/
void execute_EX(ID_EX *in, WORD input1, WORD input2, EX_MEM *new_exMem)
{
	if (in -> ALU.op == 0){
		if (in->ALU.bNegate == 1){
			new_exMem->aluResult = input1 << input2;							// sll instruction*
		} else {
			new_exMem->aluResult = input1 & input2;							// and instruction*
		}
		if (new_exMem->aluResult == 0){
			new_exMem->aluResult = 1;
		}
	}
	if (in -> ALU.op == 1){
		new_exMem->aluResult = input1 | input2;								// or instruction
		if (new_exMem->aluResult == 0){
			new_exMem->aluResult = 1;
		}
	}
	if (in -> ALU.op == 2){
		if (in -> ALU.bNegate == 1){
			new_exMem->aluResult = input1 - input2;							// sub instruction
		} else {
			new_exMem->aluResult = input1 + input2;							// add instruction
		}
	}
	if (in -> ALU.op == 3){												// slt instruction
		if (input1 < input2){
			new_exMem->aluResult = 1;											
		} else {
			new_exMem->aluResult = 0;
		}
	}
	if (in -> ALU.op == 4){												// xor instruction
		new_exMem->aluResult = input1 ^ input2;
	}
	if (in -> ALU.op == 5){												// bne instruction*
		if (input1 != input2){
			new_exMem->aluResult = 1;
		} else {
			new_exMem->aluResult = 0;
		}
	}
}

/*
This function works more or less like execute MEM() from Sim 3; it may
read or write memory. The only new feature is that you must handle SW
data formwarding - that is, the value that you write to memory might
come from the MEM/WB register ahead of you.
*/
void execute_MEM(EX_MEM *in, MEM_WB *old_memWb, WORD *mem, MEM_WB *new_memwb)
{
	if (in -> memRead == 1){
		new_memwb ->aluResult = mem[(in -> aluResult)/4];
	} else {
		new_memwb ->aluResult = 0;
	}
	if (in->memWrite == 1){
		mem[(in -> aluResult)/4] = in -> rtVal;
	}
}

/*
This function works more or less like execute updateRegs() from Sim 3;
it may update a register.
*/
void execute_WB (MEM_WB *in, WORD *regs)
{
	if (in->regWrite == 1){
		if (in->memToReg == 0){
			regs[in -> writeReg] = in -> aluResult;
		} else {
			regs[in -> writeReg] = in -> memResult;
		}
		if (in->memToReg == 0){
			regs[in -> writeReg] = in -> aluResult;
		} else {
			regs[in -> writeReg] = in -> memResult;
		}
	}
}