#
# File: vmsim.py
# Author: Arsha Wissinger
# Purpose: Compare the results of four different algorithms on traces
# of memory references.
#

import sys
import random
from collections import deque

# global vars for optimal algorithm
optTrace = {}
optVPN = []
optIndex = 0
optInit = 0

# global vars for clock algorithm
clockPointer = 0

# initialize command line arguments
def initCommand(commandLine):
    # error check command line args
    if len(commandLine)!=6:
        print("Error, incorrect number of arguments")
        sys.exit(1)
    if commandLine[1]!="-n":
        print("Error, missing -n flag")
        sys.exit(1)
    if commandLine[2].isdigit()==False:
        print("Error, number of frames must be integer")
        sys.exit(1)
    if int(commandLine[2])<1:
        print("Error, number of frames must be positive integer")
        sys.exit(1)
    if commandLine[3]!="-a":
        print("Error, missing -a flag")
        sys.exit(1)
    if commandLine[4].lower() != "opt" and commandLine[4].lower() != "rand" and commandLine[4].lower() != "clock":
        print("Error, invalid algorithm")
        sys.exit(1)
    # initialize vars
    numFrames = int(commandLine[2])
    algorithm = commandLine[4].lower()
    traceFile = commandLine[5]
    return numFrames, algorithm, traceFile
    
# get operation and address from trace line
def getTrace(traceLine):
    # error check trace line
    traceLine = traceLine.strip()
    if not traceLine:
        return None
    vals = traceLine.split()
    if len(vals)!=2:
        return None
    operation = vals[0]
    if operation != "I" and operation != "L" and operation != "S" and operation != "M":
        return None
    address = vals[1]
    # get address as int
    try:
        address = address.split(",")[0]
        address = int(address,16)
    except:
        return None
    return operation, address

# get virtual page number from address
def getVPN(address):
    return address >> 13

# runs algorithm of choice, calls algorithm function if frames full
def sim(numFrames, algorithm, traceFile):
    # initialize opt/clock algorithm if needed
    global optInit
    global optIndex
    global optVPN
    global optTrace
    global clockPointer
    clockPointer = 0
    if algorithm == "opt":
        initOpt(traceFile)
        optInit = 1
    # open trace file
    try:
        file = open(traceFile, "r")
    except:
        print("Error, could not open trace file")
        sys.exit(1)  
    # initialize variables
    curFrames = [{"vpn": None, "dirty": False, "ref": False} for _ in range(numFrames)]
    frameMap = {}
    memoryAccesses = 0
    pageFaults = 0
    writesToDisk = 0
    # read trace file
    for line in file:
        traceLine = getTrace(line)
        if traceLine is None:
            continue
        operation = traceLine[0]
        address = traceLine[1]
        vpn = getVPN(address)
        memoryAccesses += 1
        # if opt advance optIndex for all mem accesses
        if algorithm == "opt":
            if optIndex < len(optVPN):
                oldVPN = optVPN[optIndex]
                if optTrace[oldVPN] and optTrace[oldVPN][0] == optIndex:
                    optTrace[oldVPN].popleft()
            optIndex += 1
        # check if write operation
        writeOp = (operation == "S" or operation == "M")
        index = frameMap.get(vpn, None)
        # check if page in frames
        if index != None:
            if writeOp:
                curFrames[index]["dirty"] = True
            curFrames[index]["ref"] = True
            print("Address:",str(address) +", Action:", operation+", Result: hit")
            continue
        pageFaults += 1
        # page replacement
        replaceIndex = None
        for i in range(numFrames):
            if curFrames[i]["vpn"] is None:
                replaceIndex = i
                break
        if replaceIndex != None:
            curFrames[replaceIndex]["vpn"] = vpn
            curFrames[replaceIndex]["dirty"] = writeOp
            curFrames[replaceIndex]["ref"] = True
            frameMap[vpn] = replaceIndex
            print("Address:",str(address) +", Action:", operation+", Result: page fault - no eviction")
            continue
        else:
            if algorithm == "rand":
                replaceIndex = rand(numFrames)
            elif algorithm == "opt":
                replaceIndex = opt(curFrames)
            elif algorithm == "clock":
                replaceIndex = clock(curFrames, numFrames)
            # write to disk if dirty
            if curFrames[replaceIndex]["dirty"]:
                writesToDisk += 1
                print("Address:",str(address) +", Action:", operation+", Result: page fault - evict dirty")
            else:
                print("Address:",str(address) +", Action:", operation+", Result: page fault - evict clean")
            # update frame map
            oldVPN = curFrames[replaceIndex]["vpn"]
            if oldVPN in frameMap:
                del frameMap[oldVPN]
            curFrames[replaceIndex]["vpn"] = vpn
            curFrames[replaceIndex]["dirty"] = writeOp
            curFrames[replaceIndex]["ref"] = True
            frameMap[vpn] = replaceIndex
    file.close()
    print("Algorithm:", algorithm)
    print("Number of frames:       " + str(numFrames))
    print("Total memory accesses:  " + str(memoryAccesses))
    print("Total page faults:      " + str(pageFaults))
    print("Total writes to disk:   " + str(writesToDisk))

# initialize opt algorithm data structures
def initOpt(traceFile):
    global optTrace
    global optVPN
    global optInit
    global optIndex
    optTrace = {}
    optVPN = []
    optInit = 0
    optIndex = 0
    file = open(traceFile, "r")
    loopIndex = 0
    # parse trace file
    for line in file:
        traceLine = getTrace(line)
        if traceLine is None:
            continue
        address = traceLine[1]
        vpn = getVPN(address)
        # set up opt trace
        if vpn not in optTrace:
            optTrace[vpn] = []
        optVPN.append(vpn)
        optTrace[vpn].append(loopIndex)
        loopIndex += 1
    optInit = 1
    file.close()
    # change to deque for speed
    for i in optTrace:
        optTrace[i] = deque(optTrace[i])

# optimal page replacement algorithm
def opt(curFrames):
    global optTrace
    farUse = -1
    newIndex = None
    # find page not used for longest time
    for i in range(len(curFrames)):
        vpn = curFrames[i]["vpn"]
        if vpn is None or vpn not in optTrace or not optTrace[vpn]:
            nextUse = float('inf')
        else:
            nextUse = optTrace[vpn][0]
        if nextUse > farUse:
            farUse = nextUse
            newIndex = i
    return newIndex

# random page replacement algorithm
def rand(numFrames):
    return random.randint(0, numFrames - 1)

# clock page replacement algorithm
def clock(curFrames, numFrames):
    global clockPointer
    while True:
        if curFrames[clockPointer]["ref"] == False:
            replaceIndex = clockPointer
            clockPointer = (clockPointer + 1) % numFrames
            return replaceIndex
        else:
            curFrames[clockPointer]["ref"] = False
            clockPointer = (clockPointer + 1) % numFrames

def main():
    # get command line arguments
    commandOutput = initCommand(sys.argv)
    numFrames = commandOutput[0]
    algorithm = commandOutput[1]
    traceFile = commandOutput[2]
    # run selected algorithm
    sim(numFrames, algorithm, traceFile)

if __name__ == "__main__":
    main()