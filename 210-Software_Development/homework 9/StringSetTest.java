// Arsha Wissinger
// A JUnit test for class StringSet.

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class StringSetTest {

	@Test
	public void testAddRemoveToString() {

		StringSet names = new StringSet(10);
		assertEquals("{}", names.toString());
		assertTrue(names.add("Kim"));
		assertEquals("{Kim}", names.toString());
		assertTrue(names.add("Chris"));
		assertEquals("{Kim, Chris}", names.toString());
		assertTrue(names.add("Devon"));
		assertEquals("{Kim, Chris, Devon}", names.toString());
		assertTrue(names.add("Ali"));
		assertEquals("{Kim, Chris, Devon, Ali}", names.toString());

		StringSet testRemove = new StringSet(10);
		testRemove.add("Ali");
		assertFalse(testRemove.add("Ali"));
		assertFalse(testRemove.remove("Not Here"));
		assertEquals("{Ali}", testRemove.toString());
		testRemove.remove("Ali");
		assertEquals("{}", testRemove.toString());
		testRemove.add("ouch");
		testRemove.remove("ouch");
		assertEquals("{}", testRemove.toString());
		assertEquals(false, testRemove.contains("Ali"));
		testRemove.add("Kim");
		testRemove.add("Chris");
		testRemove.add("Devon");
		assertEquals("{Kim, Chris, Devon}", testRemove.toString());
		testRemove.remove("Kim");
		assertEquals("{Chris, Devon}", testRemove.toString());

		StringSet testGrow = new StringSet(2);
		assertEquals("{}", testGrow.toString());
		assertTrue(testGrow.add("Kim"));
		assertEquals("{Kim}", testGrow.toString());
		assertTrue(testGrow.add("Chris"));
		assertEquals("{Kim, Chris}", testGrow.toString());
		assertTrue(testGrow.add("Mike"));
		assertEquals("{Kim, Chris, Mike}", testGrow.toString());
		assertTrue(testGrow.add("Chet"));
		assertEquals(4, testGrow.size());
		assertEquals("{Kim, Chris, Mike, Chet}", testGrow.toString());

		StringSet testEmpty = new StringSet(0);
		assertEquals(true, testEmpty.isEmpty());
		assertEquals(0, testEmpty.size());
		assertEquals("{}", testEmpty.toString());
	}

	@Test
	public void testContains() {
		StringSet set = new StringSet(10);
		set.add("Hello");
		set.add("hey");
		assertFalse(set.contains("Hey"));
		assertTrue(set.contains("Hello"));
		set.remove("Hello");
		assertFalse(set.contains("Hello"));
	}

	@Test
	public void testSizeAndEmpty() {
		StringSet set1 = new StringSet(10);
		assertEquals(0, set1.size());
		assertTrue(set1.isEmpty());

		StringSet set2 = new StringSet(1);
		set2.add("hey");
		assertEquals(1, set2.size());
		assertFalse(set2.isEmpty());

		StringSet set3 = new StringSet(10);
		set3.add("hey");
		set3.add("how");
		set3.add("are");
		set3.add("you");
		set3.add("hey");
		assertEquals(4, set3.size());
		assertFalse(set3.isEmpty());
	}

	@Test
	public void testIntersection() {
		StringSet testSet1 = new StringSet(10);
		StringSet testSet2 = new StringSet(10);
		StringSet testAnswer = new StringSet(10);
		testSet1.add("a");
		testSet1.add("b");
		testSet1.add("c");
		testSet1.add("f");
		testSet2.add("b");
		testSet2.add("c");
		testSet2.add("e");
		testAnswer.add("b");
		testAnswer.add("c");
		assertEquals(testAnswer.toString(), testSet1.intersection(testSet2).toString());

		StringSet testOne = new StringSet(10);
		StringSet testTwo = new StringSet(10);
		testOne.add("ah");
		testOne.add("ha");
		testOne.add("aha");
		testOne.add("ahah");
		testTwo.add("ha");
		testTwo.add("aha");
		testTwo.add("ah");
		StringSet answerIntersection = testOne.intersection(testTwo);
		assertEquals(3, answerIntersection.size());
		assertTrue(answerIntersection.contains("ah"));
		assertTrue(answerIntersection.contains("ha"));
		assertTrue(answerIntersection.contains("aha"));
		assertFalse(answerIntersection.contains("ahah"));
	}

	@Test
	public void testUnion() {
		StringSet testSet1 = new StringSet(10);
		StringSet testSet2 = new StringSet(10);
		StringSet testAnswer = new StringSet(10);
		testSet1.add("a");
		testSet1.add("b");
		testSet1.add("c");
		testSet1.add("f");
		testSet2.add("b");
		testSet2.add("c");
		testSet2.add("e");
		testAnswer.add("a");
		testAnswer.add("b");
		testAnswer.add("c");
		testAnswer.add("f");
		testAnswer.add("e");
		assertEquals(testAnswer.toString(), testSet1.union(testSet2).toString());

		StringSet ints = new StringSet(10);
		StringSet intsTest = new StringSet(10);
		ints.add("how");
		ints.add("is");
		ints.add("this");
		ints.add("still");
		ints.add("testing");
		intsTest.add("it");
		intsTest.add("has");
		intsTest.add("been");
		intsTest.add("crazy");
		intsTest.add("testing");
		StringSet ans = ints.union(intsTest);
		assertEquals(9, ans.size());
		assertTrue(ans.contains("how"));
		assertTrue(ans.contains("is"));
		assertTrue(ans.contains("this"));
		assertTrue(ans.contains("still"));
		assertTrue(ans.contains("testing"));
		assertTrue(ans.contains("it"));
		assertTrue(ans.contains("has"));
		assertTrue(ans.contains("been"));
		assertTrue(ans.contains("crazy"));
	}
}