
// Arsha Wissinger
// Long Assignment #1
// This class implements the model for the cryptogram game.

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class CryptogramModel {

	private String encryptedString;
	private String answer;
	private String curGuess;
	private String[] quotes;
	private HashMap<Character, Character> map;
	public ArrayList<char[]> attempts;

	/*
	 * This is the constructor. It should read a random text from the input.txt file
	 * and do any required set up for the puzzle.
	 */
	public CryptogramModel() {
		File file = new File("input.txt");
		Random quoteNum = new Random();
		Scanner scanner;
		quotes = new String[10];
		attempts = new ArrayList<char[]>();
		map = new HashMap<Character, Character>();
		// accounting for file not found exception
		try {
			scanner = new Scanner(file);
			String fullString = "";
			int k = 0;
			while (scanner.hasNextLine()) {
				fullString = scanner.nextLine();
				quotes[k] = fullString;
				k++;
			}
			scanner.close();
			// choosing random quote
			answer = quotes[quoteNum.nextInt(10)];
			ArrayList<Character> letters = new ArrayList<Character>();
			String alphabet = "abcdefghijklmnopqrstuvwxyz";
			// shuffling letters
			for (int i = 0; i < alphabet.length(); i++) {
				letters.add(alphabet.charAt(i));
			}
			Collections.shuffle(letters);
			// hashing all the letters as keys to their scrambled counterpart
			for (int i = 0; i < 26; i++) {
				map.put(alphabet.charAt(i), letters.get(i));
			}
			String curString = answer;
			// encrypting string, outer loop iterates through alphabet
			for (int i = 0; i < 26; i++) {
				// inner loop iterates through the string length, changes all default letters to
				// their encrypted value
				for (int j = 0; j < answer.length(); j++) {
					// if char is upper case
					if (Character.isUpperCase(answer.charAt(j))) {
						if (Character.toLowerCase(answer.charAt(j)) == alphabet.charAt(i)) {
							if (j == 0) {
								curString = Character.toUpperCase(letters.get(i)) + curString.substring(j + 1);
							} else {
								curString = curString.substring(0, j) + Character.toUpperCase(letters.get(i))
										+ curString.substring(j + 1);
							}
						}
					} else {
						// if char is lower case
						if (alphabet.charAt(i) == answer.charAt(j)) {
							if (j == 0) {
								curString = letters.get(i) + curString.substring(j + 1);
							} else {
								curString = curString.substring(0, j) + letters.get(i) + curString.substring(j + 1);
							}
						}
					}
				}
			}
			encryptedString = curString;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	/*
	 * This adds a pair to the decryption attempt, which is a set of guesses from
	 * the user.
	 */
	public void setReplacement(char encryptedChar, char guess) {
		char[] temp = new char[] { encryptedChar, guess };
		attempts.add(temp);
	}

	/*
	 * Return the fully encrypted String.
	 */
	public String getEncryptedString() {
		return encryptedString;
	}

	/*
	 * Return the String with all the current guesses applied. Any encrypted letters
	 * without current guesses should be noted with spaces.
	 */
	public String getCurrentGuess() {
		return curGuess;
	}

	/*
	 * return the answer
	 */
	public String getAnswer() {
		return answer;
	}

}
