// Arsha Wissinger
// This program is used to simulate a game of MadLibs where the user is prompted
// for inputs that shape the story.

import java.util.Scanner;

public class MadLibs {

	public static void main(String[] args) {
		String story = "It was ??? cats and dogs when a ??? jumped out at ??? causing them to ???.";
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Type of precipitation: ");
		String precipitation = keyboard.nextLine() + "ing";
		System.out.print("An animal: ");
		String animal = keyboard.nextLine();
		System.out.print("A fameous person: ");
		String fameousPerson = keyboard.nextLine();
		System.out.print("Something you do when scared: ");
		String scaredAction = keyboard.nextLine();
		keyboard.close();
		System.out.println();
		System.out.print("It was " + precipitation + " cats and dogs when a " + animal + " jumped out at "
				+ fameousPerson + " causing them to " + scaredAction + ".");
	}
}
