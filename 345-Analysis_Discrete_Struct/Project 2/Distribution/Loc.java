
// Authors: Arsha Wissinger and Melanie Lotz
// This class is used to create a location on the graph holding data 
// such as if it was visited or if it is a potential solution

public class Loc {
	public final int row;
	public final int col;
	private String val;

	public Boolean bfsVisited;
	public Boolean dfsVisited;
	public Boolean maybe;

	// constructor
	// x is row, y is column
	public Loc(int x, int y, String val) {
		this.row = x;
		this.col = y;
		this.val = val;
		this.bfsVisited = false;
		this.dfsVisited = false;
		this.maybe = false;
	}

	// returns Loc in the form (row, col)
	public String toString() {
		return "(" + row + ", " + col + ")";
	}

	// returns the String value at this location
	public String getVal() {
		return val;
	}

	// sets the node bfs value to visited
	public void bfsVisited() {
		this.bfsVisited = true;
	}

	// sets the node dfs value to visited
	public void dfsVisited() {
		this.dfsVisited = true;
	}

}
