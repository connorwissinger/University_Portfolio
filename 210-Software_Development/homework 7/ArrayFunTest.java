
/** 
 * This class has @Test methods for testing all methods in ArrayFun.java.
 * The assertions are very limited, but each of the Java methods have an 
 * @Test method started.  Add more assertions to ensure your methods work.
 * 
 * @author Rick Mercer and Arsha Wissinger
 * 
 */
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Scanner;

import org.junit.Test;

public class ArrayFunTest {

	// If you include this instance variable, you can use myFun in all @Tests:
	private ArrayFun myFun = new ArrayFun();

	@Test
	public void testNumberOfPairs1() {
		String[] array = { "a", "b", "b", "a" };
		assertEquals(1, myFun.numberOfPairs(array));
		assertEquals(3, myFun.numberOfPairs(new String[] { "abba", "abba", "abba", "abba" }));
		assertEquals(0, myFun.numberOfPairs(new String[] { "a", "b", "c" }));
		assertEquals(0, myFun.numberOfPairs(new String[] { "a", "A", "a" }));
		assertEquals(2, myFun.numberOfPairs(new String[] { "aBc", "aBc", "Xyz", "Xyz" }));
		assertEquals(2, myFun.numberOfPairs(new String[] { "A", "A", "A", "Xyz" }));
		assertEquals(0, myFun.numberOfPairs(new String[] { "a" }));
		assertEquals(0, myFun.numberOfPairs(new String[] {}));
	}

	@Test
	public void testNumberOfPairs() {
		assertEquals(1, myFun.numberOfPairs(new String[] { "1", "1", "a" }));
		assertEquals(3, myFun.numberOfPairs(new String[] { "1", "1", "2", "2", "3", "3" }));
		assertEquals(1, myFun.numberOfPairs(new String[] { "a", "A", "a", "A", "A", "a" }));
		assertEquals(1, myFun.numberOfPairs(new String[] { "about", "time", "time" }));
		assertEquals(0, myFun.numberOfPairs(new String[] {}));
		assertEquals(8, myFun.numberOfPairs(new String[] { "1", "1", "1", "1", "1", "1", "1", "1", "1" }));
	}

	@Test
	public void testSumGreaterThan() {
		double[] x = { 1, 2, 3 };
		assertFalse(myFun.sumGreaterThan(x, 6));
		assertTrue(myFun.sumGreaterThan(new double[] { 1.1, 2.2, 3.3 }, 4.0));
		assertFalse(myFun.sumGreaterThan(new double[] { 1.1, 2.2, 3.3 }, 6.6));
		assertFalse(myFun.sumGreaterThan(new double[] { -1.1, -2.2, -3.3 }, -6.5));
		assertFalse(myFun.sumGreaterThan(new double[] {}, -1.0));
		assertTrue(myFun.sumGreaterThan(new double[] { 10, -20, 30 }, 15));
	}

	@Test
	public void testFrequency1() {
		Scanner scanner = new Scanner("5 0 1 3 2 1 5 2 6 3 6 3 4 7 9 10 8");
		int[] result = myFun.frequency(scanner);
		assertEquals(11, result.length);
		assertEquals(11, result.length);
		assertEquals(1, result[0]);
		assertEquals(2, result[1]);
		assertEquals(2, result[2]);
		assertEquals(3, result[3]);
		assertEquals(1, result[4]);
		assertEquals(2, result[5]);
		assertEquals(2, result[6]);
		assertEquals(1, result[7]);
		assertEquals(1, result[8]);
		assertEquals(1, result[9]);
		assertEquals(1, result[10]);
	}

	@Test
	public void testHowMany() {
		String[] two = { "5", "5" };
		assertEquals(2, myFun.howMany(two, "5"));
		String[] three = { "0", "1" };
		assertEquals(1, myFun.howMany(three, "0"));
		String[] four = { "5", "4", "4", "45", "4", "-5" };
		assertEquals(1, myFun.howMany(four, "5"));
		String[] five = { "A", "a", "A", "a" };
		assertEquals(2, myFun.howMany(five, "A"));
		String[] six = { "B", "B", "B", "B" };
		assertEquals(4, myFun.howMany(six, "B"));
		String[] seven = { "And", "there", "goes", "another" };
		assertEquals(1, myFun.howMany(seven, "another"));
		String[] eight = {};
		assertEquals(0, myFun.howMany(eight, "anything?"));
	}

	@Test
	public void testEvensLeft() {
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8 };
		myFun.evensLeft(a);
		for (int i = 0; i <= 3; i++) {
			assertEquals(0, a[i] % 2);
		}
		for (int i = 4; i <= 6; i++) {
			assertEquals(1, a[i] % 2);
		}
		int[] b = { 1, 0, 1, 0, 1, 1, 0 };
		myFun.evensLeft(b);
		for (int i = 0; i <= 2; i++) {
			assertEquals(0, b[i] % 2);
		}
		int[] c = { 3, 3, 2 };
		myFun.evensLeft(c);
		for (int i = 1; i <= 2; i++) {
			assertEquals(1, c[i] % 2);
		}
		int[] d = { 1, -2, 3, -4, 6 };
		myFun.evensLeft(d);
		for (int i = 0; i <= 2; i++) {
			assertEquals(0, d[i] % 2);
		}
		int[] e = { 1, -2, 3, -4, 6 };
		myFun.evensLeft(e);
		for (int i = 3; i <= 4; i++) {
			assertEquals(1, e[i] % 2);
		}
	}

	@Test
	public void testReplace1() {
		char[] a = { 'A', 'B', 'C', 'D', 'B' };
		char[] a1 = myFun.replaced(a, 'B', 'Z');
		assertEquals('A', a1[0]);
		assertEquals('Z', a1[1]);
		char[] b = { 'A', 'B', 'C', 'D', 'B' };
		char[] b1 = myFun.replaced(b, 'B', '+');
		assertEquals('+', b1[1]);
		assertEquals('+', b1[4]);
		char[] c = { 'A', 'B', 'C', 'C', 'B' };
		char[] c1 = myFun.replaced(c, 'C', 'L');
		assertEquals('L', c1[2]);
		assertEquals('L', c1[3]);
		char[] d = {};
		char[] d1 = myFun.replaced(d, 'n', 'T');
		assertEquals(0, d1.length);
	}

	@Test
	public void testShiftNTimes2() {
		int[] x = { 1, 2, 3, 4 };
		myFun.shiftNTimes(x, 2);
		assertEquals(3, x[0]);
		assertEquals(4, x[1]);
		assertEquals(1, x[2]);
		assertEquals(2, x[3]);
		int[] y = { 1, 2, 3, 4, 5, 6, 7 };
		myFun.shiftNTimes(y, 3);
		assertEquals(7, y[3]);
		int[] z = { 1, 2, 3, 4, 5, 6, 7 };
		myFun.shiftNTimes(z, 0);
		assertEquals(1, z[0]);
		int[] a = { 3 };
		myFun.shiftNTimes(a, 5);
		assertEquals(3, a[0]);
	}

	@Test
	public void testFound1() {
		String[] a = { "A", "B", "C" };
		assertTrue(myFun.found("A", a));
		String[] b = { "A", "B", "C" };
		assertTrue(myFun.found("A", b));
		assertFalse(myFun.found("a", b));
		String[] d = { "a", "b", "c", "d" };
		assertFalse(myFun.found("x", d));
		String[] e = {};
		assertFalse(myFun.found("x", e));
	}

	@Test
	public void testRange() {
		int[] x = { -1, 1, -2, 2, -3, 4, -4, 4 };
		assertEquals(8, myFun.range(x));
		int[] a = { 1, 2, 3, 4 };
		assertEquals(3, myFun.range(a));
		int[] b = { 1, 2, -3, 4 };
		assertEquals(7, myFun.range(b));
		int[] c = { 99 };
		assertEquals(0, myFun.range(c));
		int[] d = { 99, 98 };
		assertEquals(1, myFun.range(d));
	}

	@Test
	public void testLargestWidth3() {
		int[] b = { 1, 4, 2, 1, 4, 1, 4 };
		int b1 = myFun.largestWidth(b);
		assertEquals(6, b1);
		int[] c = { 5, 5, 5, 5 };
		int c1 = myFun.largestWidth(c);
		assertEquals(4, c1);
		int[] d = { 99 };
		int d1 = myFun.largestWidth(d);
		assertEquals(1, d1);
		int[] e = {};
		int e1 = myFun.largestWidth(e);
		assertEquals(0, e1);
		int[] f = { 1, 2, 1, 1, 3, 3, 3, 3, 1 };
		int f1 = myFun.largestWidth(f);
		assertEquals(9, f1);
	}

	@Test
	public void testThrees() {
		assertFalse(myFun.threes(new int[] { 1, 2, 1, 2, 1 }));
		assertTrue(myFun.threes(new int[] { 2, 1, 3, 5 }));
		assertFalse(myFun.threes(new int[] { 2, 1, 4, 6 }));
		assertTrue(myFun.threes(new int[] { 9, 2, 4, 2, 5 }));
		assertTrue(myFun.threes(new int[] { 1, 3, 5, 2, 2, 2 }));
		assertTrue(myFun.threes(new int[] { -1, -3, -5 }));
		assertFalse(myFun.threes(new int[] { 1, 3 }));
		assertFalse(myFun.threes(new int[] { 4 }));
		assertFalse(myFun.threes(new int[] {}));
	}

}