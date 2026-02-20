/**
 * StringSet objects store a set of strings.
 * 
 * @author Rick Mercer and Arsha Wissinger
 */

public class StringSet {

	private int numElements;
	private String[] elements;
	private int setCapacity;

	public StringSet(int capacity) {
		numElements = 0;
		elements = new String[capacity];
		setCapacity = capacity;
	}

	// Add a string to this StringSet if it is not already in this StringSet.
	// This StringSet may be filled to capacity. If so, grow the array.
	public boolean add(String stringToAdd) {
		if (contains(stringToAdd) == true) {
			return false;
		}
		if (numElements == setCapacity) {
			String[] temp = new String[setCapacity + 1];
			for (int i = 0; i < setCapacity; i++) {
				temp[i] = elements[i];
			}
			temp[setCapacity] = stringToAdd;
			numElements++;
			setCapacity++;
			elements = temp;
		} else {
			elements[numElements] = stringToAdd;
			numElements++;
		}
		return true;
	}

	// Determine if stringToAdd is, or is not in this set
	public boolean contains(String stringToAdd) {
		for (int i = 0; i < numElements; i++) {
			if (elements[i] != null) {
				if (elements[i].equals(stringToAdd)) {
					return true;
				}
			}
		}
		return false;
	}

	// Return how many consecutive meaningful elements are in the array
	public int size() {
		return numElements;
	}

	// Return true if there are no elements in this set
	public boolean isEmpty() {
		if (numElements == 0) {
			return true;
		}
		return false;
	}

	// toString shows all elements surrounded by curly braces { } and
	// all elements separated by ", " as shown in this @Test method.
	//
	// @Test
	// public void testToString() {
	// StringSet names = new StringSet(10);
	// assertEquals("{}", names.toString());
	// assertTrue(names.add("Kim"));
	// assertEquals("{Kim}", names.toString());
	// assertTrue(names.add("Chris"));
	// assertEquals("{Kim, Chris}", names.toString());
	// assertTrue(names.add("Devon"));
	// assertEquals("{Kim, Chris, Devon}", names.toString());
	// assertTrue(names.add("Ali"));
	// assertEquals("{Kim, Chris, Devon, Ali}", names.toString());
	// }
	//
	public String toString() {
		String elementString = "{";
		for (int i = 0; i < numElements; i++) {
			if (elements[i] != null) {
				if (i == numElements - 1) {
					elementString += elements[i];
				} else {
					elementString += elements[i] + ", ";
				}
			}
		}
		elementString += "}";
		return elementString;
	}

	// Remove element if it is in this set and return true, otherwise leave
	// this set unchanged and return false
	public boolean remove(String element) {
		String[] updatedSet = new String[setCapacity - 1];
		if (contains(element) == false) {
			return false;
		}
		int tally = 0;
		if (contains(element) == true) {
			for (int i = 0; i < numElements; i++) {
				if (elements[i] != null) {
					if (!(elements[i].equals(element))) {
						updatedSet[tally] = elements[i];
						tally++;
					}
				}
			}
			elements = updatedSet;
			numElements--;
		}
		return true;
	}

	// Complete method intersection to return the intersection of two StringSets.
	// oneStringSet.intersection(StringSet other) returns a StringSet that contains
	// all elements of oneStringSet that also belong to other. For example,
	// {"a", "b", "c"}.intersection ({"b", "c", "d"})) returns {"b", "c"}
	// Do not modify either StringSet involved in the message.
	//
	public StringSet intersection(StringSet other) {
		int newCount = 0;
		String[] inBothSets = new String[100];
		for (int i = 0; i < other.numElements; i++) {
			for (int j = 0; j < numElements; j++) {
				if (other.elements[i].equals(elements[j])) {
					inBothSets[newCount] = elements[j];
					newCount++;
				}
			}
		}
		StringSet answer = new StringSet(newCount);
		for (int i = 0; i < newCount; i++) {
			answer.add(inBothSets[i]);
		}
		return answer;
	}

	// Complete method union to return the union of two StringSets.
	// oneStringSet.union(StringSet other) should return a StringSet that contains
	// all
	// elements that are in oneStringSet or in other, possibly both. For example,
	// {"a", "b", "c", "f"}.union( {"b", "c", "e"}) returns {"a", "b", "c", "e",
	// "f"}.
	// Do not modify either StringSet involved in the message.
	//
	public StringSet union(StringSet other) {
		int newCount = 0;
		String[] combined = new String[100];
		for (int i = 0; i < numElements; i++) {
			combined[i] = elements[i];
			newCount++;
		}
		for (int i = 0; i < other.numElements; i++) {
			int tempCount = 0;
			for (int j = 0; j < newCount; j++) {
				if (!(other.elements[i].equals(combined[j]))) {
					tempCount++;
				}
			}
			if (tempCount == newCount) {
				combined[newCount] = other.elements[i];
				newCount++;
			}
		}
		StringSet answer = new StringSet(newCount);
		for (int i = 0; i < newCount; i++) {
			answer.elements[i] = combined[i];
			answer.numElements++;
		}
		return answer;
	}
}