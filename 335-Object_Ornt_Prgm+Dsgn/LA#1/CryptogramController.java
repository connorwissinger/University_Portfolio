
// Arsha Wissinger
// Long Assignment #1
// This class implements the controller for the cryptogram game.

public class CryptogramController {

	private CryptogramModel game;
	private String curString;

	/*
	 * This is the constructor. Set appropriate values.
	 */
	public CryptogramController(CryptogramModel model) {
		game = model;
		curString = "";
		String temp = game.getAnswer();
		// creating the initial empty string for guess progress
		for (int i = 0; i < temp.length(); i++) {
			if (temp.charAt(i) != '.' && temp.charAt(i) != ',' && temp.charAt(i) != '!' && temp.charAt(i) != '"'
					&& temp.charAt(i) != '-' && temp.charAt(i) != '\'') {
				curString += " ";
			} else {
				curString += temp.charAt(i);
			}
		}
	}

	/*
	 * Return true if the game is over, false otherwise.
	 */
	public boolean isGameOver() {
		if (this.getUsersProgress().equals(game.getAnswer())) {
			return true;
		} else {
			return false;
		}
	}

	/*
	 * Make a guess. Keep in mind that users can update guesses for specific
	 * letters.
	 */
	public void makeReplacement(char letterToReplace, char guess) {
		game.setReplacement(letterToReplace, guess);
		String answer = game.getAnswer();
		String encrypted = game.getEncryptedString();
		// loop iterates through string and replaces characters that are told to swap
		for (int j = 0; j < answer.length(); j++) {
			if (Character.isUpperCase(encrypted.charAt(j))) {
				if (Character.toLowerCase(encrypted.charAt(j)) == letterToReplace) {
					curString = curString.substring(0, j) + Character.toUpperCase(guess) + curString.substring(j + 1);
				}
			} else {
				if (encrypted.charAt(j) == letterToReplace) {
					curString = curString.substring(0, j) + guess + curString.substring(j + 1);
				}
			}
		}
	}

	/*
	 * Get the encrypted quote for the view to display.
	 */
	public String getEncryptedQuote() {
		return game.getEncryptedString();
	}

	/*
	 * Get appropriate information from the Model for the view to display so the
	 * user can see their progress.
	 */
	public String getUsersProgress() {
		return curString;
	}

}
