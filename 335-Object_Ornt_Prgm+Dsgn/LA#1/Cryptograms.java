
// Arsha Wissinger
// Long Assignment #1
// This class implements the user interface for the cryptogram game.

import java.util.Scanner;

public class Cryptograms {

	public static void main(String[] args) {
		// creating class objects
		CryptogramModel model = new CryptogramModel();
		CryptogramController controller = new CryptogramController(model);
		Scanner scanner = new Scanner(System.in);

		// starting game with initial print statements
		System.out.println(controller.getEncryptedQuote());
		System.out.print("Enter the letter to replace: ");
		String a = scanner.next();
		char letterToReplace = a.charAt(0);
		System.out.print("Enter its replacement: ");
		String b = scanner.next();
		char replaced = b.charAt(0);
		controller.makeReplacement(letterToReplace, replaced);

		// continuously loops until player has won and game is completed
		while (controller.isGameOver() == false) {
			System.out.println(controller.getUsersProgress());
			System.out.println(controller.getEncryptedQuote());
			System.out.println("Enter the letter to replace: ");
			a = scanner.next();
			letterToReplace = a.charAt(0);
			System.out.println("Enter its replacement: ");
			b = scanner.next();
			replaced = b.charAt(0);
			controller.makeReplacement(letterToReplace, replaced);
		}

		// closing the game with ending print statements
		scanner.close();
		System.out.println(controller.getUsersProgress());
		System.out.println(controller.getEncryptedQuote());
		System.out.println("You got it!");
	}

}
