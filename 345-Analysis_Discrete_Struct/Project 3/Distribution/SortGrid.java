// Author - Arsha Wissinger
// This file SortGrid.java is used to take a grid input (2d array) and sort its values depending on two varying definitions of sorted.

public class SortGrid {

	// Definition 1: A sorted grid is one where, if you laid the rows side by side,
	// the resulting array would be sorted.
	public static void sortA(Grid g) {
		bubbleSort(g);
	}

	// Definition 2: A sorted grid is one where each element is less than or equal
	// to the elements directly to the right and directly down from itself.
	public static void sortB(Grid g) {
		bubbleSort(g);
	}

	// This is a private bubblesort method used to take the grid and bubblesort its
	// values.
	private static void bubbleSort(Grid g) {
		while (g.isSortedA() == false) {
			for (int i = 0; i < g.size(); i++) {
				for (int j = 0; j < g.size(); j++) {
					if (j == g.size() - 1) {
						if (i == g.size() - 1) {
							continue;
						} else {
							int a = g.getIntVal(i, j);
							int b = g.getIntVal(i + 1, 0);
							if (a > b) {
								g.swap(i, j, i + 1, 0);
							}
						}
					} else {
						int a = g.getIntVal(i, j);
						int b = g.getIntVal(i, j + 1);
						if (a > b) {
							g.swap(i, j, i, j + 1);
						}
					}
				}
			}
		}
	}

}
