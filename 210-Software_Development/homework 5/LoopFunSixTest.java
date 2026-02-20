
// Arsha Wissinger
// This program is used to test the 6 methods from loopfunsix.
/**
 * This unit test is a beginning of a JUnit test for the 6 methods in the
 * file LoopFunSix.java. You do not need to add assertions to testSqrt().
 * 
 * @author Rick Mercer and Arsha Wissinger
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class LoopFunSixTest {

	// The one instance variable that is accessible to all methods
	private LoopFunSix loopFun = new LoopFunSix();

	@Test
	public void testGCDWhen() {
		assertEquals(3, loopFun.GCD(3, 0));
		assertEquals(4, loopFun.GCD(-4, -16));
		assertEquals(378, loopFun.GCD(378, 378));
		assertEquals(378, loopFun.GCD(378, 0));
		assertEquals(378, loopFun.GCD(0, 378));
		assertEquals(1, loopFun.GCD(3, 2));
		assertEquals(5, loopFun.GCD(10, 5));
		assertEquals(5, loopFun.GCD(15, 25));
		assertEquals(5, loopFun.GCD(25, 10));
		assertEquals(5, loopFun.GCD(-25, 10));
		assertEquals(5, loopFun.GCD(-25, -10));
		assertEquals(5, loopFun.GCD(25, -10));
	}

	@Test
	public void testSqrt() {
		assertEquals(4.0, loopFun.sqrt(16.0));
		assertEquals(10.0, loopFun.sqrt(100));
		assertEquals(1.414213562373095, loopFun.sqrt(2));
		assertEquals(1.457189074897283, loopFun.sqrt(2.1234));
		assertEquals(3.162277660168379, loopFun.sqrt(10.0));
		assertEquals(1000.0, loopFun.sqrt(1000000.0));
		assertEquals(2.0, loopFun.sqrt(4.0));
	}

	@Test
	public void sumInScanner() {
		Scanner streamOne = new Scanner("3 1 2 4");
		assertEquals(10, loopFun.sumInScanner(streamOne));

		Scanner streamTwo = new Scanner("-3 1 -2");
		assertEquals(-4, loopFun.sumInScanner(streamTwo));

		Scanner streamThree = new Scanner("5 6 7 8");
		assertEquals(26, loopFun.sumInScanner(streamThree));

		Scanner streamFour = new Scanner("-5 -6 -7 -8");
		assertEquals(-26, loopFun.sumInScanner(streamFour));

		Scanner streamFive = new Scanner("100 150 -200");
		assertEquals(50, loopFun.sumInScanner(streamFive));
	}

	@Test
	public void testFactorial() {
		assertEquals(1, loopFun.factorial(1));
		assertEquals(2, loopFun.factorial(2));
		assertEquals(6, loopFun.factorial(3));
		assertEquals(24, loopFun.factorial(4));
		assertEquals(120, loopFun.factorial(5));
		assertEquals(720, loopFun.factorial(6));
		assertEquals(5040, loopFun.factorial(7));
		assertEquals(40320, loopFun.factorial(8));
		assertEquals(362880, loopFun.factorial(9));
		assertEquals(3628800, loopFun.factorial(10));
	}

	@Test
	public void testReverseString() {
		assertEquals("654321", loopFun.reverseString("123456"));
		assertEquals("rethgiferiF", loopFun.reverseString("Firefighter"));
		assertEquals("!olleH", loopFun.reverseString("Hello!"));
		assertEquals("4-321-", loopFun.reverseString("-123-4"));
		assertEquals("hcuo", loopFun.reverseString("ouch"));
	}

	@Test
	public void charPipechar() {
		// Rick is providing edge cases that could possibly be misinterpreted
		assertTrue(loopFun.charPipechar("")); // there is no !
		assertTrue(loopFun.charPipechar("s")); // there is no !
		assertTrue(loopFun.charPipechar("!")); // no char before and after ! is good
		assertTrue(loopFun.charPipechar("!s")); // okay
		assertFalse(loopFun.charPipechar("s!!s"));
		assertTrue(loopFun.charPipechar("!!"));
		assertTrue(loopFun.charPipechar("aa!aa!"));
		assertTrue(loopFun.charPipechar("!ba!ac"));
		assertTrue(loopFun.charPipechar("!s"));
	}

}