// Arsha Wissinger
// This program prints true if the first 2 characters in the string also
// appear at the end of the string in the same order, and false otherwise.

import java.util.Scanner;

public class EndsMatch {

	public static void main(String[] args) {
		System.out.print("Enter a string: ");
		Scanner keyboard = new Scanner(System.in);
		String word = keyboard.nextLine();
		System.out.println();
		keyboard.close();
		if (word.length() <= 1) {
			System.out.println("false");
		}
		if (word.length() == 2) {
			System.out.println("true");
		}
		if (word.length() > 2) {
			String beginning = word.substring(0, 2);
			String end = word.substring(word.length() - 2, word.length());
			System.out.println(beginning.equals(end));
		}
	}
}
