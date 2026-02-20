// Arsha Wissinger
// This program is used to read in a full name and rearrange it into the correct format.

import java.util.Scanner;

public class NameRearranged {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Enter a name in the form of 'First I Last': ");
		String name = keyboard.nextLine();
		keyboard.close();
		int first_space = name.indexOf(" ");
		String firstName = name.substring(0, first_space);
		String middleLast = name.substring(first_space + 1, name.length());
		int secondSpace = middleLast.indexOf(" ");
		String middleInitial = middleLast.substring(0, secondSpace);
		String lastName = middleLast.substring(secondSpace + 1, middleLast.length());
		System.out.print(lastName + ", " + firstName + " " + middleInitial + ".");
	}
}
