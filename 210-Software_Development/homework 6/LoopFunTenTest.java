
/**
 * This class is a JUnit test to test the 10 methods in LoopFunTen
 * 
 * @author Rick Mercer and Arsha Wissinger
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;

import org.junit.Test;

public class LoopFunTenTest {

	// The one instance variable that is accessible to all assertion below.
	// All messages should be in the form of loopFun.methodName(argument(s))
	private LoopFunTen loopFun = new LoopFunTen();

	@Test
	public void testRangeInScanner() {
		assertEquals(2, loopFun.rangeInScanner(new Scanner("2 3 4")));
		assertEquals(6, loopFun.rangeInScanner(new Scanner("2 5 7 8")));
		assertEquals(15, loopFun.rangeInScanner(new Scanner("2 5 -7 8")));
		assertEquals(5, loopFun.rangeInScanner(new Scanner("-1 -2 -3 -4 -5 -6")));
		assertEquals(50, loopFun.rangeInScanner(new Scanner("-25 25")));
		assertEquals(195, loopFun.rangeInScanner(new Scanner("150 200 10 5")));
		assertEquals(4000, loopFun.rangeInScanner(new Scanner("2000 -1000 3000")));
		assertEquals(100, loopFun.rangeInScanner(new Scanner("100")));
	}

	@Test
	public void testhowMany() {
		assertEquals(2, loopFun.howMany(new Scanner("test the first test"), "test"));
		assertEquals(2, loopFun.howMany(new Scanner("here are five words here"), "here"));
		assertEquals(0, loopFun.howMany(new Scanner("here are five words here"), "not"));
		assertEquals(3, loopFun.howMany(new Scanner("a MMM b b a b 23 a b"), "a"));
		assertEquals(4, loopFun.howMany(new Scanner("a MMM b b a b 23 a b"), "b"));
		assertEquals(4, loopFun.howMany(new Scanner("no way no way no way no way"), "way"));
		assertEquals(1, loopFun.howMany(new Scanner("a b c d e f g h i j k l m n o p"), "p"));
	}

	@Test
	public void testWordperfectPercentage() {
		assertEquals(0.33333, loopFun.perfectPercentage(new Scanner("1 2 100")), 0.00001);
		assertEquals(0.25,
				loopFun.perfectPercentage(new Scanner("80 90 100 72 65 49 90 88 90 100 90 100 100 74 93 99")), 0.00001);
		assertEquals(0.14285, loopFun.perfectPercentage(new Scanner("80 90 72 65 49 90 88 90 90 100 100 74 93 99")),
				0.00001);
		assertEquals(1.0, loopFun.perfectPercentage(new Scanner("100 100 100")), 0.00001);
		assertEquals(1.0, loopFun.perfectPercentage(new Scanner("100")), 0.00001);
		assertEquals(.5, loopFun.perfectPercentage(new Scanner("100 25 30 100")), 0.00001);
	}

	@Test
	public void testFibonacci() {
		assertEquals(8, loopFun.fibonacci(6));
		assertEquals(13, loopFun.fibonacci(7));
		assertEquals(21, loopFun.fibonacci(8));
		assertEquals(55, loopFun.fibonacci(10));
		assertEquals(233, loopFun.fibonacci(13));
		assertEquals(610, loopFun.fibonacci(15));
		assertEquals(2584, loopFun.fibonacci(18));
		assertEquals(4181, loopFun.fibonacci(19));
		assertEquals(1, loopFun.fibonacci(1));
		assertEquals(1, loopFun.fibonacci(2));
	}

	@Test
	public void testIsPrime() {
		assertTrue(loopFun.isPrime(23));
		assertFalse(loopFun.isPrime(6));
		assertTrue(loopFun.isPrime(13));
		assertFalse(loopFun.isPrime(8));
		assertTrue(loopFun.isPrime(17));
		assertFalse(loopFun.isPrime(10));
		assertTrue(loopFun.isPrime(19));
		assertFalse(loopFun.isPrime(25));
		assertTrue(loopFun.isPrime(61));
		assertFalse(loopFun.isPrime(100));
	}

	@Test
	public void testhowSwedish() {
		assertEquals(2, loopFun.howSwedish("abbabba"));
		assertEquals(3, loopFun.howSwedish("abbabbabba"));
		assertEquals(3, loopFun.howSwedish("abbabbacadabba"));
		assertEquals(2, loopFun.howSwedish("cabba ABBAz"));
		assertEquals(1, loopFun.howSwedish("AAbBaA"));
		assertEquals(1, loopFun.howSwedish("gabbac"));
		assertEquals(0, loopFun.howSwedish(""));
	}

	@Test
	public void testDoubleUp() {
		assertEquals("aabbcc", loopFun.doubleUp("abc"));
		assertEquals("LLoouuddFFaarrtt", loopFun.doubleUp("LoudFart"));
		assertEquals("oouucchh", loopFun.doubleUp("ouch"));
		assertEquals("ggrreeaatt  ddaayy", loopFun.doubleUp("great day"));
		assertEquals("ffoorrtthheehhoorrddee", loopFun.doubleUp("forthehorde"));
		assertEquals("ffiirreeffiigghhtteerr", loopFun.doubleUp("firefighter"));
		assertEquals("oonnee  ddaayy", loopFun.doubleUp("one day"));
	}

	@Test
	public void testVowelCount() {
		assertEquals(10, loopFun.vowelCount("a e i o u A E I O U"));
		assertEquals(5, loopFun.vowelCount("A E I O U"));
		assertEquals(1, loopFun.vowelCount("U"));
		assertEquals(0, loopFun.vowelCount("y+_x1Y2x!y"));
		assertEquals(0, loopFun.vowelCount(""));
		assertEquals(7, loopFun.vowelCount("Today is a great day!"));
	}

	@Test
	public void testNumberOfPairs() {
		assertEquals(2, loopFun.numberOfPairs("abbba"));
		assertEquals(0, loopFun.numberOfPairs(""));
		assertEquals(0, loopFun.numberOfPairs("abc"));
		assertEquals(3, loopFun.numberOfPairs("aabbcc"));
		assertEquals(2, loopFun.numberOfPairs("!!!"));
		assertEquals(3, loopFun.numberOfPairs("mmmm"));
		assertEquals(2, loopFun.numberOfPairs("mmOmm"));
		assertEquals(0, loopFun.numberOfPairs("mMOzZ"));
	}

	@Test
	public void testAllMsLeft() {
		// This line will be yellow and lose a point or 2 due to the || (or). However,
		// we are counting code coverage in LoopTenFun.java only, not this JUnit test.
		assertTrue("MBa".equals(loopFun.allMsLeft("BaM")) || "MaB".equals(loopFun.allMsLeft("BaM")));
		assertTrue("MMMto the oon".equals(loopFun.allMsLeft("to the MMMoon"))
				|| "MMMto the oon".equals(loopFun.allMsLeft("to the MMMoon")));
		assertTrue("MMMMMMOOO".equals(loopFun.allMsLeft("MMMOOOMMM"))
				|| "MMMMMMOOO".equals(loopFun.allMsLeft("MMMOOOMMM")));
		assertTrue("M".equals(loopFun.allMsLeft("M")) || "M".equals(loopFun.allMsLeft("M")));
		assertTrue("Ba".equals(loopFun.allMsLeft("Ba")) || "aB".equals(loopFun.allMsLeft("Ba")));
		assertTrue("".equals(loopFun.allMsLeft("BaM")) || "".equals(loopFun.allMsLeft("")));
	}
}