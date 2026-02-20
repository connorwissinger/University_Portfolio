
// Author: Arsha Wissinger
// This java class is designed to take a grid of Loc's and use a breadth first search to 
// find the first letter in the grid. After the first letter is found this class implements 
// a depth first search to find the following letters of the string.

import java.util.ArrayList;

public class Puzzle {

	public Puzzle(Grid GRID) {
		grid = GRID;
		size = grid.size();
	}

	private int strIndex; // current index location of string (letter we are finding)
	private int size; // size of the grid
	private int offset; // how many extra elements were added to deque that need to be removed
	private ArrayList<Loc> toBeReset; // list of elements to have their dfsVisited reset.
	private Deque<Loc> deque; // deque structure, can be implemented as queue or stack
	private Grid grid; // the grid of Loc's

	// This method is used to implement a breadth first search and find the starting
	// letter
	// of the string, it will then take this letter and call the depthFirstSearch
	// method to use a
	// depth first search to find the following letters of the string.
	public String find(String string, int m, int n) {
		deque = new Deque<Loc>();
		int x = m;
		int y = n;
		strIndex = 0;
		String answer = "";
		Loc start = grid.getLoc(x, y);
		deque.addToBack(start);
		deque.addToFront(start);
		start.bfsVisited();
		// loop for breadth first search to keep queing unseen values until the proper
		// starting value
		// is found.
		while (deque.size() > 0) {
			try {
				Loc first = (Loc) deque.peekFirst();
				// if first is the correct letter, start a depth first search
				if (first.getVal().equals(string.substring(0, 1))) {
					toBeReset = new ArrayList<Loc>();
					offset = 0;
					depthFirstSearch(string, first.row, first.col);
					// if the correct word path has been found, assemble the answer and print it
					if (offset > 0) {
						for (int i = 0; i < offset - string.length() + 1; i++) {
							deque.getFirst();
						}
						while (deque.peekFirst() != first) {
							Loc tempAnswer = (Loc) deque.getFirst();
							answer = tempAnswer.toString() + answer;
						}
						first = (Loc) deque.getFirst();
						answer = first.toString() + answer;
						deque = new Deque<Loc>();
						return answer;
						// if the correct word path was not found, reset everything and start trying
						// again
					} else {
						strIndex = 0;
						// reset the deque to where it was when the BFS started
						while (!deque.isEmpty() && first != (Loc) deque.peekFirst()) {
							deque.getFirst();
						}
						// reset all dfsVisited values
						for (int i = 0; i < toBeReset.size(); i++) {
							Loc temp = (Loc) toBeReset.get(i);
							temp.dfsVisited = false;
						}
						if (!(deque.isEmpty())) {
							Loc temp = (Loc) deque.getFirst();
							x = temp.row;
							y = temp.col;
						}
					}
					// if first is not the correct letter then pop it off the deque and continue the
					// search
				} else {
					Loc temp = (Loc) deque.getFirst();
					x = temp.row;
					y = temp.col;
				}
			} catch (EmptyDequeException e) {
				e.printStackTrace();
			}
			// que UP value
			Loc a = grid.getLoc(x - 1, y);
			if (x != 0 && a.bfsVisited == false) {
				deque.addToBack(a);
				a.bfsVisited();
			}
			// que RIGHT value
			Loc b = grid.getLoc(x, y + 1);
			if (y != size - 1 && b.bfsVisited == false) {
				deque.addToBack(b);
				b.bfsVisited();
			}
			// que DOWN value
			Loc c = grid.getLoc(x + 1, y);
			if (x != size - 1 && c.bfsVisited == false) {
				deque.addToBack(c);
				c.bfsVisited();
			}
			// que LEFT value
			Loc d = grid.getLoc(x, y - 1);
			if (y != 0 && d.bfsVisited == false) {
				deque.addToBack(d);
				d.bfsVisited();
			}
		}
		// if answer was never found return answer and reset deque
		deque = new Deque<Loc>();
		return answer;
	}

	// This method is used to implement the depth first search element of the class.
	// It takes the string and starting values and recursively ques its neighbors.
	private void depthFirstSearch(String str, int x, int y) throws EmptyDequeException {
		// base case if word is found
		if (strIndex >= str.length()) {
			return;
		}
		Loc first = (Loc) deque.peekFirst();
		first.dfsVisited();
		toBeReset.add(first);
		// if index of string is not last character in the string
		if (strIndex + 1 <= str.length()) {
			// if first is the correct next value, keep it on the deque and que its
			// neighbors
			if (str.substring(strIndex, strIndex + 1).equals(first.getVal())) {
				first.maybe = true;
				strIndex++;
				// if first is not correct value
			} else {
				// if first could be the right answer (in case we need to backtrack)
				if (first.maybe == true) {
					first = (Loc) deque.getFirst();
					Loc second = (Loc) deque.getFirst();
					deque.addToFront(first);
					offset--;
					strIndex--;
					depthFirstSearch(str, second.row, second.col);
					// if first is not potentially the right answer
				} else {
					deque.getFirst();
					offset--;
					first.dfsVisited = false;
					return;
				}
			}
			// if index of string is at end of string and cant index i+1
		} else {
			// if first is the correct next value, keep it on the deque and que its
			// neighbors
			if (str.substring(strIndex).equals(first.getVal())) {
				first.maybe = true;
				strIndex++;
				// if first is not correct value
			} else {
				// if first could be the right answer (in case we need to backtrack)
				if (first.maybe == true) {
					first = (Loc) deque.getFirst();
					Loc second = (Loc) deque.getFirst();
					deque.addToFront(first);
					offset--;
					strIndex--;
					depthFirstSearch(str, second.row, second.col);
					// if first is not potentially the right answer
				} else {
					deque.getFirst();
					offset--;
					first.dfsVisited = false;
					return;
				}
			}
		}
		// que UP neighbor
		if (x > 0) {
			Loc m = grid.getLoc(first.row - 1, first.col);
			if (m.dfsVisited == false) {
				deque.addToFront(m);
				offset++;
				depthFirstSearch(str, first.row - 1, first.col);
			}
		}
		// que RIGHT neighbor
		if (y < size - 1) {
			Loc n = grid.getLoc(first.row, first.col + 1);
			if (n.dfsVisited == false) {
				deque.addToFront(n);
				offset++;
				depthFirstSearch(str, first.row, first.col + 1);
			}
		}
		// que DOWN neighbor
		if (x < size - 1) {
			Loc l = grid.getLoc(first.row + 1, first.col);
			if (l.dfsVisited == false) {
				deque.addToFront(l);
				offset++;
				depthFirstSearch(str, first.row + 1, first.col);
			}
		}
		// que LEFT neighbor
		if (y > 0) {
			Loc o = grid.getLoc(first.row, first.col - 1);
			if (o.dfsVisited == false) {
				deque.addToFront(o);
				offset++;
				depthFirstSearch(str, first.row, first.col - 1);
			}
		}
	}

}
