// Arsha Wissinger
// This is a collection of tests for ArrayPriorityList.java.

package tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** 
 * A JUnit test for ArrayPriorityList.
 * 
 *@author Rick Mercer
*/

import model.ArrayPriorityList;
import model.PriorityList;

public class ArrayPriorityListTest {

	@Test
	public void testGenericity() {
		ArrayPriorityList<String> stringList = new ArrayPriorityList<String>();
		stringList.insertElementAt(0, "A");
		stringList.insertElementAt(1, "B");
		stringList.insertElementAt(2, "C");

		ArrayPriorityList<Integer> intList = new ArrayPriorityList<Integer>();
		intList.insertElementAt(0, 1);
		intList.insertElementAt(0, 2);
		intList.insertElementAt(0, 3);

		ArrayPriorityList<Double> doubleList = new ArrayPriorityList<Double>();
		doubleList.insertElementAt(0, 1.1);
		doubleList.insertElementAt(0, 2.2);
		doubleList.insertElementAt(0, 3.3);
	}

	// This is provided to test toArray that has proven difficult to understand
	@Test
	public void testToArrayReturnsACloneOfTheInstanceVariable() {
		PriorityList<Integer> list = new ArrayPriorityList<Integer>();

		list.insertElementAt(0, 77);
		list.insertElementAt(1, 88);
		list.insertElementAt(2, 99);

		Object[] result = list.toArray();
		// Make sure the new array built in toArray has capacity == n
		assertEquals(3, result.length);
		// Make sure the elements and indexes match in the Object[]
		assertEquals(77, result[0]);
		assertEquals(88, result[1]);
		assertEquals(99, result[2]);

		// Make sure you did simply not return a reference to data
		// because a change to result should NOT affect data
		result[0] = 12345678;
		result[1] = Integer.MAX_VALUE;
		result[2] = Integer.MIN_VALUE;
		// Cast need in the assertions
		assertEquals(77, (int) list.getElementAt(0));
		assertEquals(88, (int) list.getElementAt(1));
		assertEquals(99, (int) list.getElementAt(2));
	}

	// We'll discuss exceptions and -> lambdas in class (this is not in Rick's book)
	@Test
	public void testThrowsExpection() {
		PriorityList<String> list = new ArrayPriorityList<String>();
		list.insertElementAt(0, "1st");
		assertThrows(IllegalArgumentException.class, () -> list.insertElementAt(2, "No"));
		assertThrows(IllegalArgumentException.class, () -> list.removeElementAt(2));
		assertThrows(IllegalArgumentException.class, () -> list.getElementAt(2));
		assertThrows(IllegalArgumentException.class, () -> list.insertElementAt(-1, "No"));
		assertThrows(IllegalArgumentException.class, () -> list.removeElementAt(-1));
		assertThrows(IllegalArgumentException.class, () -> list.getElementAt(-1));
		assertThrows(IllegalArgumentException.class, () -> list.lowerPriorityOf(2));
		assertThrows(IllegalArgumentException.class, () -> list.raisePriorityOf(2));
		assertThrows(IllegalArgumentException.class, () -> list.lowerPriorityOf(-1));
		assertThrows(IllegalArgumentException.class, () -> list.raisePriorityOf(-1));
		assertThrows(IllegalArgumentException.class, () -> list.moveToLast(2));
		assertThrows(IllegalArgumentException.class, () -> list.moveToTop(2));
		assertThrows(IllegalArgumentException.class, () -> list.moveToLast(-1));
		assertThrows(IllegalArgumentException.class, () -> list.moveToTop(-1));
	}

	@Test
	public void testInsertAtIndex0Twice() {
		PriorityList<String> list = new ArrayPriorityList<String>();
		list.insertElementAt(0, "First");
		list.insertElementAt(0, "New First");
		assertEquals(false, list.isEmpty());
		assertEquals("New First", list.getElementAt(0));
		assertEquals("First", list.getElementAt(1));
	}

	@Test
	public void testInsertAndRemove() {
		PriorityList<String> test = new ArrayPriorityList<String>();
		assertEquals(true, test.isEmpty());
		test.insertElementAt(0, "Hello");
		test.insertElementAt(0, "Hi");
		test.insertElementAt(0, "How");
		test.insertElementAt(0, "Are");
		test.insertElementAt(0, "You");
		assertEquals(false, test.isEmpty());
		assertEquals(5, test.size());
		assertEquals("How", test.getElementAt(2));
		assertEquals("You", test.getElementAt(0));
		assertEquals("Hello", test.getElementAt(4));
		test.removeElementAt(0);
		test.removeElementAt(1);
		assertEquals(3, test.size());
		assertEquals("Are", test.getElementAt(0));
		assertEquals("Hi", test.getElementAt(1));
		assertEquals("Hello", test.getElementAt(2));
		test.removeElementAt(1);
		assertEquals("Are", test.getElementAt(0));
		assertEquals("Hello", test.getElementAt(1));
		assertEquals(2, test.size());
		test.insertElementAt(2, "Two");
		test.insertElementAt(0, "Zero");
		assertEquals(4, test.size());
		assertEquals("Zero", test.getElementAt(0));
		assertEquals("Two", test.getElementAt(3));
	}

	@Test
	public void testPriority() {
		PriorityList<String> test = new ArrayPriorityList<String>();
		assertEquals(true, test.isEmpty());
		test.insertElementAt(0, "5");
		test.insertElementAt(0, "4");
		test.insertElementAt(0, "3");
		test.insertElementAt(0, "2");
		test.insertElementAt(0, "1");
		assertEquals(false, test.isEmpty());
		test.lowerPriorityOf(2);
		test.raisePriorityOf(3);
		assertEquals("3", test.getElementAt(2));
		test.lowerPriorityOf(0);
		test.lowerPriorityOf(1);
		assertEquals("1", test.getElementAt(2));
		test.raisePriorityOf(2);
		test.raisePriorityOf(1);
		assertEquals("1", test.getElementAt(0));
		test.raisePriorityOf(4);
		test.raisePriorityOf(3);
		test.raisePriorityOf(2);
		test.raisePriorityOf(1);
		assertEquals("5", test.getElementAt(0));
	}

	@Test
	public void testMoveToFrontAndLast() {
		PriorityList<String> test = new ArrayPriorityList<String>();
		assertEquals(true, test.isEmpty());
		test.insertElementAt(0, "5");
		test.insertElementAt(0, "4");
		test.insertElementAt(0, "3");
		test.insertElementAt(0, "2");
		test.insertElementAt(0, "1");
		test.moveToLast(2);
		assertEquals(5, test.size());
		assertEquals("3", test.getElementAt(4));
		test.moveToLast(1);
		assertEquals("2", test.getElementAt(4));
		test.moveToLast(4);
		assertEquals("2", test.getElementAt(4));

		PriorityList<String> testFront = new ArrayPriorityList<String>();
		testFront.insertElementAt(0, "5");
		testFront.insertElementAt(0, "4");
		testFront.insertElementAt(0, "3");
		testFront.insertElementAt(0, "2");
		testFront.insertElementAt(0, "1");
		testFront.moveToTop(4);
		assertEquals("5", testFront.getElementAt(0));
		testFront.moveToTop(4);
		assertEquals("4", testFront.getElementAt(0));
		testFront.moveToTop(4);
		assertEquals("3", testFront.getElementAt(0));
		testFront.moveToTop(4);
		assertEquals("2", testFront.getElementAt(0));
	}

}