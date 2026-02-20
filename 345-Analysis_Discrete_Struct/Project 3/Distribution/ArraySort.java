// Author - Arsha Wissinger
// This file, ArraySort.java is used to take a 1d array and sort it using information given about the data.

public class ArraySort {

	/*
	 * ● array: the input array 
	 * ● num: the input number (1-7)--see above 
	 * ● d: the d value for #4–all other cases will ignore this
	 */
	public static void sort(Array array, int num, int d) {
		array.initExtra(array.length());
		mergeSort(array, 0, array.length() - 1);
	}

	// this is a mergeSort method used to take a 1d array and use the merge sort
	// algorithm to sort it in ascending order
	private static void mergeSort(Array array, int i, int j) {
		if (j - i < 1) {
			return;
		}
		int m = (j + i) / 2;
		mergeSort(array, i, m);
		mergeSort(array, m + 1, j);
		merge(array, i, m, m + 1, j);
	}

	// this is the mergeSort helper method merge which is doing the recombining of
	// the array in sorted order.
	private static void merge(Array array, int i, int m, int n, int j) {
		int q = i;
		int index = i;
		while (i <= m || n <= j) {
			if (i > m) {
				array.setExtraVal(index, array.getVal(n));
				index++;
				n++;
			} else if (n > j) {
				array.setExtraVal(index, array.getVal(i));
				index++;
				i++;
			} else if (array.getVal(i) <= array.getVal(n)) {
				array.setExtraVal(index, array.getVal(i));
				index++;
				i++;
			} else {
				array.setExtraVal(index, array.getVal(n));
				index++;
				n++;
			}
		}
		for (int x = q; x < j + 1; x++) {
			array.setVal(x, array.getExtraVal(x));
		}
	}

	// this is a selectionSort method used to take an array and use selection sort
	// (find the min every time and swap it with the value in the array that we are
	// currently at).
	private static void selectionSort(Array array) {
		int a = 0;
		while (a < array.length()) {
			int minIndex = a;
			int min = array.getVal(a);
			for (int j = a; j < array.length(); j++) {
				int temp = array.getVal(j);
				if (temp < min) {
					min = temp;
					minIndex = j;
				}
			}
			int temp = array.getVal(a);
			array.setVal(a, min);
			array.setVal(minIndex, temp);
			a++;
		}
	}

}
