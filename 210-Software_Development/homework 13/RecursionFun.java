
/**
 * Complete these ten methods using recursion, no loops. The array processing
 * algorithms require private helper method(s).
 * 
 * The comment specifications sometimes us rf as an instance of this class with
 * the recursive method assuming your JUnit test has this instance variable.
 * 
 * RecursionFun rf = new RecursionFun();
 * 
 * An important negative and easy way to lose points: -6 out of 7 points If you
 * use a loop instead of recursion even though your method works.
 *
 * @author Rick Mercer and Arsha Wissinger
 */

import java.util.Arrays;

public class RecursionFun {

	///////////////////////////////////////////////////////////////////////////////
	// Complete recursive method combinations that returns from n choose k.
	// See presentation 16_SimpleRecursion.pdf for an explanation and definition.
	//
	// rf.combinations(5, 1) returns 5
	// rf.combinations(5, 5) returns 1
	// rf.combinations(52, 5) returns 2598960
	//
	// Precondition n >= 1 and k >= 1
	//
	public int combinations(int n, int k) {
		if (n == k) {
			return 1;
		}
		if (k == 1) {
			return n;
		} else {
			return combinations(n - 1, k - 1) + combinations(n - 1, k);
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Return n! Use recursion, do not use a loop.
	//
	// rf.factorial(0) returns 1
	// rf.factorial(1) returns 1
	// rf.factorial(2) returns 2
	// rf.factorial(5) returns 5*4*3*2*1
	//
	public int factorial(int n) {
		if (n == 0) {
			return 1;
		}
		if (n == 1) {
			return 1;
		}
		return n * factorial(n - 1);
	}

	///////////////////////////////////////////////////////////////////////////////
	// Return true if str is a palindrome, a string that reads the same in reverse
	// order in a case sensitive fashion. Use recursion, do not use a loop.
	//
	// rf.isPalindrome("") returns true
	// rf.isPalindrome("X") returns true
	// rf.isPalindrome("racecar") returns true
	// rf.isPalindrome("abba") returns true
	// rf.isPalindrome("aBba") returns false
	//
	public boolean isPalindrome(String str) {
		if (str.length() <= 1) {
			return true;
		}
		if (str.charAt(0) != str.charAt(str.length() - 1)) {
			return false;
		} else {
			return isPalindrome(str.substring(1, str.length() - 1));
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Place an underscore between any two characters that are == and next to each
	// other. Use recursion, do not use a loop.
	//
	// rf.underScore("xxyy")) returns x_xy_y
	// rf.underScore("abc")) returns abc
	// rf.underScore("hello")) returns "hel_lo"
	// rf.underScore("aaaa") returns "a_a_a_a"
	//
	public String underScore(String str) {
		if (str.length() <= 1) {
			return str;
		} else {
			if (str.charAt(0) == str.charAt(1)) {
				return str.charAt(0) + "_" + underScore(str.substring(1));
			} else {
				return str.substring(0, 1) + underScore(str.substring(1));
			}
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Return the number of time char ch exists in the given string.
	// This is case sensitive 'c' does not match 'C'.
	// Use recursion, do not use a loop.
	//
	// assertEquals(0, rf.howMany('X', "abcde"));
	// assertEquals(1, rf.howMany('a', "abcde"));
	// assertEquals(3, rf.howMany('a', "abacdea"));
	// assertEquals(2, rf.howMany('C', "CcC")); // Case Sensitive
	//
	public int howMany(char ch, String str) {
		if (str.length() == 1) {
			if (str.charAt(0) == ch) {
				return 1;
			} else {
				return 0;
			}
		}
		if (str.charAt(0) == ch) {
			return 1 + howMany(ch, str.substring(1));
		} else {
			return howMany(ch, str.substring(1));
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Return the number of times a pair occurs in a string. This is case
	// sensitive. 'a' != 'A'. A pair is any two character values that are
	// equal and next to each other.
	//
	// rf.numberOfPairs("") returns 0
	// rf.numberOfPairs("a") returns 0
	// rf.numberOfPairs("aaa") returns 2
	// rf.numberOfPairs("ababa") returns 0
	// rf.numberOfPairs("aabbbaa") returns 4
	// rf.numberOfPairs("aAbBb") returns 0
	//
	public int numberOfPairs(String str) {
		if (str.length() <= 1) {
			return 0;
		} else {
			if (str.charAt(0) == str.charAt(1)) {
				return 1 + numberOfPairs(str.substring(1));
			} else {
				return 0 + numberOfPairs(str.substring(1));
			}
		}
	}

	///////////////////////////////////////////////////////////////////////////
	/////// array processing where private helper methods are required ////////
	///////////////////////////////////////////////////////////////////////////

	///////////////////////////////////////////////////////////////////////////////
	// Complete recursive method reverseArray that reverses the array elements
	// in a filled array of ints. Use recursion, do not use a loop.
	//
	// int[] a = { 2, 4, 6 };
	// rf.reverseArray(a);
	// assertEquals(6, a[0]);
	// assertEquals(4, a[1]);
	// assertEquals(2, a[2]);
	//
	// You'll need a private helper method.
	//
	// Precondition: x.length > 0
	//
	public void reverseArray(int[] x) {
		reverseArrayHelper(x, 0, x.length - 1);
	}

	private void reverseArrayHelper(int[] x, int startIndex, int endIndex) {
		if (startIndex >= endIndex) {
			return;
		}
		if (startIndex < endIndex) {
			int temp = x[startIndex];
			x[startIndex] = x[endIndex];
			x[endIndex] = temp;
			reverseArrayHelper(x, startIndex + 1, endIndex - 1);
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Write recursive method arrayRange that returns the maximum integer minus
	// the minimum integer in the filled array of ints. Use recursion; do not
	// use a loop. The following assertions must pass (note the shortcut way to
	// pass a reference to a new array--it saves your writing a bit of code:
	//
	// assertEquals(2, rf.arrayRange(new int[] { 1, 2, 3 }));
	// assertEquals(2, rf.arrayRange(new int[] { 3, 2, 1 }));
	// assertEquals(0, rf.arrayRange(new int[] { 3 }));
	// assertEquals(3, rf.arrayRange(new int[] { -3, -2, -5, -4 }));
	//
	// You'll need two private helper methods
	//
	// Precondition: a.length > 0
	//
	public int arrayRange(int[] a) {
		return arrayRangeMax(a, a[0]) - arrayRangeMin(a, a[0]);
	}

	private int arrayRangeMin(int[] a, int x) {
		if (a.length == 1) {
			if (a[0] < x) {
				return a[0];
			} else {
				return x;
			}
		}
		if (a[0] < x) {
			x = a[0];
			return arrayRangeMin(Arrays.copyOfRange(a, 1, a.length), x);
		} else {
			return arrayRangeMin(Arrays.copyOfRange(a, 1, a.length), x);
		}
	}

	private int arrayRangeMax(int[] a, int x) {
		if (a.length == 1) {
			if (a[0] > x) {
				return a[0];
			} else {
				return x;
			}
		}
		if (a[0] > x) {
			x = a[0];
			return arrayRangeMax(Arrays.copyOfRange(a, 1, a.length), x);
		} else {
			return arrayRangeMax(Arrays.copyOfRange(a, 1, a.length), x);
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Return true if nums has all int elements in ascending order.
	// If not sorted, return false. You'll need a private helper method.
	//
	public boolean isSorted(int[] nums) {
		return isSortedHelper(nums);
	}

	private boolean isSortedHelper(int[] nums) {
		if (nums.length == 1) {
			return true;
		}
		if (nums[0] <= nums[1]) {
			return isSortedHelper(Arrays.copyOfRange(nums, 1, nums.length));
		} else {
			return false;
		}
	}

	///////////////////////////////////////////////////////////////////////////////
	// Complete method found to return true if search is found in strs.
	// If not found, return false. You will need a private helper method
	public boolean found(String search, String[] strs) {
		return foundHelper(search, strs);
	}

	private boolean foundHelper(String search, String[] strs) {
		if (strs.length == 1) {
			if (strs[0].equals(search)) {
				return true;
			} else {
				return false;
			}
		} else {
			if (strs[0].equals(search)) {
				return true;
			} else {
				return foundHelper(search, Arrays.copyOfRange(strs, 1, strs.length));
			}
		}
	}

}