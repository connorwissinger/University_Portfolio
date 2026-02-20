
// Arsha Wissinger 
// Project 1
// Class ArrList is used to implement an array for 345 Project 1.

public class ArrList {

	private Array array;
	private int front;
	private int back;
	private int numElements;
	private int arraySize;

	// constructor
	public ArrList() {
		array = new Array(11);
		front = 0;
		back = 0;
		numElements = 0;
		arraySize = 11;
	}

	// adds value "num" to the end of the array
	public void addLast(int num) {
		// if array is full and requires resize
		if (arraySize == numElements) {
			array.resize(arraySize * 2, front, back);
			arraySize = arraySize * 2;
			array.setVal(back % arraySize, num);
			front = 0;
			back++;
			numElements++;
		} else {
			// if array isn't full
			array.setVal(back % arraySize, num);
			back++;
			numElements++;
		}
	}

	// adds value "num" to the start of the array
	public void addFirst(int num) {
		// if array is empty and can add at start
		if (numElements == 0) {
			array.setVal(0, num);
			return;
		}
		// if array is full and requires resize
		if (numElements == arraySize) {
			array.resize(arraySize * 2, front, back);
			arraySize = arraySize * 2;
			front = 0;
			back = numElements;
		}
		Array tempArray = new Array(arraySize);
		int index = 0;
		for (int i = 0; i < back; i++) {
			if (i == 0) {
				tempArray.setVal(i, num);
				numElements++;
				back++;
			} else {
				tempArray.setVal(i, array.getVal(index));
				index++;
			}
		}
		array = tempArray;
	}

	// adds a value "num" to a array at the given index 'i'
	public void add(int i, int num) throws ListIndexOutOfBoundsException {
		// exception if index is out of array bounds
		if (i > arraySize || i < 0) {
			throw new ListIndexOutOfBoundsException();
		} else {
			// if array is full and requires resize, resize the array
			if (numElements == arraySize) {
				array.resize(arraySize * 2, front, back);
				arraySize = arraySize * 2;
			}
			if (i >= front && i <= back) {
				Array tempArray = new Array(arraySize);
				int index = 0;
				for (int j = 0; j < back; j++) {
					if (j == i) {
						tempArray.setVal(j, num);
						numElements++;
						back++;
					} else {
						tempArray.setVal(j, array.getVal(index));
						index++;
					}
				}
				array = tempArray;
			} else {
				// if array is not full and does not require resize
				array.setVal(i, num);
				numElements++;
				back = i;
			}
		}
	}

	// returns the value of element as the index "i"
	public int get(int i) throws ListIndexOutOfBoundsException {
		// exception if index is out of array bounds
		if (i > arraySize || i < 0) {
			throw new ListIndexOutOfBoundsException();
		}
		return array.getVal((i + front) % arraySize);
	}

	// returns the index of the first occurrence of "num" in the array
	// or -1 if the number "num" is not found
	public int indexOf(int num) {
		for (int i = front; i < back; i = (i + 1) % arraySize) {
			int tempVal = array.getVal((i) % arraySize);
			if (tempVal == num) {
				return (i) % arraySize;
			}
		}
		return -1;
	}

	// returns true if value "num" is in the array or false if value "num" is not
	// found
	public boolean contains(int num) {
		for (int i = front; i < back; i++) {
			int tempVal = array.getVal((i) % arraySize);
			if (tempVal == num) {
				return true;
			}
		}
		return false;
	}

	// returns true if the array is empty and false otherwise
	public boolean isEmpty() {
		if (numElements == 0) {
			return true;
		}
		return false;
	}

	// returns the index of the last occurrence of integer "num" in the array
	// or returns -1 if "num" is not found within the array
	public int lastIndexOf(int num) {
		// reverse indexes the array to find last occurrence
		for (int i = back - 1; i >= 0; i = (i - 1) % arraySize) {
			int tempVal = array.getVal((i + front) % arraySize);
			if (tempVal == num) {
				return (i + front) % arraySize;
			}
		}
		return -1;
	}

	// removes and returns the first element in the array
	public int removeFirst() throws EmptyListException {
		// if list is empty throw an EmptyListException
		if (numElements == 0) {
			throw new EmptyListException();
		} else {
			// if the number of elements drops below a fourth of the array size
			// resize the array
			int tempElement = array.getVal(front);
			double ratio = ((double) numElements / (double) arraySize);
			double oneFourth = ((double) 1 / (double) 4);
			if (ratio <= oneFourth && arraySize > 11) {
				array.resize(arraySize / 2, front + 1, back);
				back--;
				numElements--;
			} else {
				// if array does not require resize
				front++;
				numElements--;
			}
			return tempElement;
		}
	}

	// removes and returns the last element in the array
	public int removeLast() throws EmptyListException {
		// if array is empty, throw an EmptyListException
		if (numElements == 0) {
			throw new EmptyListException();
		} else {
			// if array requires resize, resize the array
			int tempElement = array.getVal((back - 1) % arraySize);
			double ratio = ((double) numElements / (double) arraySize);
			double oneFourth = ((double) 1 / (double) 4);
			if (ratio <= oneFourth && arraySize > 11) {
				array.resize(arraySize / 2, front, back - 1);
				back--;
				numElements--;
			} else {
				// if array does not require resize
				back--;
				numElements--;
			}
			return tempElement;
		}
	}

	// remove and return the value at index "i"
	public int removeByIndex(int i) throws EmptyListException, ListIndexOutOfBoundsException {
		// if array is empty, throw an EmptyListException
		if (numElements == 0) {
			throw new EmptyListException();
		} else if (i > arraySize || i < 0) {
			// if index is outside of array bounds, throw a ListIndexOutOfBoundsException
			throw new ListIndexOutOfBoundsException();
		} else {
			int tempVal = array.getVal((front + i) % arraySize);
			Array tempArray = new Array(arraySize);
			int index = 0;
			for (int j = front; j < back + 1; j++) {
				if (j % arraySize != (i + front % arraySize)) {
					tempArray.setVal(index, array.getVal(j % arraySize));
					index++;
				} else {
					numElements--;
					back--;
				}
			}
			array = tempArray;
			front = 0;
			// if array requires resize, resize the array
			double ratio = ((double) numElements / (double) arraySize);
			double oneFourth = ((double) 1 / (double) 4);
			if (ratio <= oneFourth && arraySize > 11) {
				array.resize(arraySize / 2, front, back);
			}
			return tempVal;
		}
	}

	// removes the first occurrence of value "num" in the array
	public boolean removeByValue(int num) throws EmptyListException {
		boolean found = false;
		// looking for element and setting found to true if element "num" is found
		for (int i = front; i < back; i++) {
			int temp = array.getVal(i % arraySize);
			if (temp == num) {
				Array tempArray = new Array(arraySize);
				int index = 0;
				for (int j = 0; j < back; j++) {
					if (j != i) {
						tempArray.setVal(index, array.getVal(j));
						index++;
					} else {
						numElements--;
						back--;
					}
				}
				array = tempArray;
				found = true;
				break;
			}
		}
		// if the array requires resize, resize the array
		double ratio = ((double) numElements / (double) arraySize);
		double oneFourth = ((double) 1 / (double) 4);
		if (ratio <= oneFourth && arraySize > 11) {
			array.resize(arraySize / 2, front, back);
		}
		if (found == true) {
			return true;
		} else {
			return false;
		}
	}

	// removes elements from index "i" (inclusive) to index "j" (inclusive)
	public void removeRange(int i, int j) throws ListIndexOutOfBoundsException, EmptyListException {
		// if array is empty, throw EmptyListException
		if (numElements == 0) {
			throw new EmptyListException();
		} else if (i > arraySize || i < 0 || i > j || j > arraySize) {
			// if index 'i' or 'j' is out of the array bounds, throw
			// ListIndexOutOfBoundsException
			throw new ListIndexOutOfBoundsException();
		} else {
			Array tempArray = new Array(arraySize);
			int index = 0;
			for (int k = 0; k < back; k++) {
				if (k >= i && k <= j) {
					numElements--;
				} else {
					tempArray.setVal(index, array.getVal(k));
					index++;
				}
			}
			array = tempArray;
			back -= (j - i) + 1;
			// if array requires resize, resize the array
			double ratio = ((double) numElements / (double) arraySize);
			double oneFourth = ((double) 1 / (double) 4);
			if (ratio <= oneFourth && arraySize > 11) {
				array.resize(arraySize / 2, front, back);
			}
		}
	}

	// replaces element at index "index" with integer "num" and returns the replaced
	// element
	public int set(int index, int num) throws ListIndexOutOfBoundsException {
		// if index is out of array bounds, throw ListIndexOutOfBoundsException
		if (index >= arraySize || index < 0) {
			throw new ListIndexOutOfBoundsException();
		} else {
			int temp = array.getVal(index);
			array.setVal(index, num);
			return temp;
		}
	}

	// returns the number of elements in the list
	public int size() {
		return numElements;
	}

	// required for testing
	public int getAccessCount() {
		return array.getAccessCount();
	}

	// required for testing
	public void resetAccessCount() {
		array.resetAccessCount();
	}

}
