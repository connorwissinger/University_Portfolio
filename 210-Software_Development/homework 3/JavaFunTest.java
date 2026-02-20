
// Arsha Wissinger
// This program is used to test java methods based on the given specifications.
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class JavaFunTest {

	// Need an instance of a class to send messages to JavaFun messages
	JavaFun functions = new JavaFun();

	@Test
	public void testTriangleArea() {
		assertEquals(0.5, functions.triangleArea(1.0, 1.0));
		assertEquals(2.0, functions.triangleArea(2.0, 2.0));
		assertEquals(12.5, functions.triangleArea(5.0, 5.0));
	}

	@Test
	public void testRange() {
		assertEquals(1020.4, functions.range(45.0, 100.0), 0.01);
		assertEquals(0.0, functions.range(90.0, 100.0), 0.01);
		assertEquals(883.69, functions.range(30.0, 100.0), 0.01);
	}

	@Test
	public void testMiddleTwo() {
		assertEquals("ab", functions.middleTwo("ab"));
		assertEquals("ab", functions.middleTwo("abc"));
		assertEquals("fi", functions.middleTwo("firefighter"));
		assertEquals("el", functions.middleTwo("hello"));
	}

	@Test
	public void testAntimatter() {
		assertEquals("Anti-", functions.antiMatter(""));
		assertEquals("Anti-paper", functions.antiMatter("paper"));
		assertEquals("Anti-fun", functions.antiMatter("fun"));
	}

	@Test
	public void testAbba() {
		assertEquals("", functions.abba("", ""));
		assertEquals("ToinfinityinfinityTo", functions.abba("To", "infinity"));
		assertEquals("andbeyondbeyondand", functions.abba("and", "beyond"));
		assertEquals("abba", functions.abba("a", "b"));
	}

	@Test
	public void testRound() {
		assertEquals(0.0, functions.round(0.4, 0));
		assertEquals(5.6, functions.round(5.55, 1));
		assertEquals(0.235, functions.round(0.2345, 3));
	}

	@Test
	public void testMakeTags() {
		assertEquals("<i>Yay</i>", functions.makeTags("i", "Yay"));
		assertEquals("<round>large</round>", functions.makeTags("round", "large"));
		assertEquals("<int>TOUCHDOWN</int>", functions.makeTags("int", "TOUCHDOWN"));
	}

	@Test
	public void testSplitstring() {
		assertEquals("Wil dcat", functions.splitString("Wildcat"));
		assertEquals("a b", functions.splitString("ab"));
		assertEquals("firef ighter", functions.splitString("firefighter"));
	}

	@Test
	public void testInlat() {
		assertEquals("aplpe", functions.inLat("apple"));
		assertEquals("ashra", functions.inLat("arsha"));
		assertEquals("jcoab", functions.inLat("jacob"));
	}

	@Test
	public void testInTrouble() {
		assertTrue(functions.inTrouble(true, true));
		assertTrue(functions.inTrouble(false, false));
		assertFalse(functions.inTrouble(false, true));
		assertFalse(functions.inTrouble(true, false));
	}

	@Test
	public void alone() {
		assertTrue(functions.alone(13, 99));
		assertTrue(functions.alone(21, 19));
		assertFalse(functions.alone(13, 13));
		assertFalse(functions.alone(21, 38));
	}

	@Test
	public void testNearTen() {
		assertTrue(functions.nearTen(1));
		assertTrue(functions.nearTen(19731));
		assertFalse(functions.nearTen(47));
		assertTrue(functions.nearTen(99));
	}

	@Test
	public void testLikeSix() {
		assertTrue(functions.likeSix(6, 4));
		assertTrue(functions.likeSix(29, 23));
		assertFalse(functions.likeSix(14, 7));
		assertTrue(functions.likeSix(2, 4));
	}

	@Test
	public void testEndCAP() {
		assertEquals("ELL", functions.endCAP("ell"));
		assertEquals("fORT", functions.endCAP("fort"));
		assertEquals("firefighTER", functions.endCAP("firefighter"));
	}

	@Test
	public void testCloseTo20() {
		assertFalse(functions.closeTo20(17));
		assertTrue(functions.closeTo20(58));
		assertFalse(functions.closeTo20(61));
		assertFalse(functions.closeTo20(40));
		assertTrue(functions.closeTo20(39));
	}

	@Test
	public void testIsLeapYear() {
		assertTrue(functions.isLeapYear(2024));
		assertTrue(functions.isLeapYear(2000));
		assertFalse(functions.isLeapYear(2001));
		assertTrue(functions.isLeapYear(2004));
		assertFalse(functions.isLeapYear(2100));
		assertFalse(functions.isLeapYear(2023));
		assertTrue(functions.isLeapYear(2048));
		assertFalse(functions.isLeapYear(2047));
	}
}