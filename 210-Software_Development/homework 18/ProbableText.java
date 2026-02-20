// Arsha Wissinger
// This java class is used to iterate through text and return probable text.

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
import java.util.Random;

public class ProbableText {

	public static void main(String[] args) {
		ProbableText rw = new ProbableText("Alice.txt", 12); // 6 is ngram length
		System.out.println();
		rw.printRandom(240); // #characters to print

	}

	HashMap<String, ArrayList<Character>> allNgrams = new HashMap();

	public ProbableText(String fileName, int ngramLength) {
		File file = new File(fileName);
		StringBuffer words = new StringBuffer();
		Scanner scanner;
		try {
			scanner = new Scanner(file);
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				line = line + " ";
				words.append(line);
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		fillHash(words, ngramLength);
	}

	private void fillHash(StringBuffer words, int ngramLength) {
		for (int i = 0; i < words.length() - 1 - ngramLength; i++) {
			String key = words.substring(i, i + ngramLength);
			Character follower = words.charAt(i + ngramLength);
			if (allNgrams.containsKey(key)) {
				allNgrams.get(key).add(follower);
			} else {
				ArrayList<Character> followers = new ArrayList<>();
				followers.add(follower);
				allNgrams.put(key, followers);
			}
		}
	}

	private void printRandom(int j) {
		Random ranNum = new Random();
		int start = ranNum.nextInt(allNgrams.size() - 50);
		String startingNgram = "";
		Set<String> allKeys = allNgrams.keySet();
		Iterator<String> index = allKeys.iterator();
		int i = 0;
		while (index.hasNext()) {
			if (i == start) {
				startingNgram = index.next();
			}
			index.next();
			i++;
		}
		StringBuffer textGenerated = generateText(j, startingNgram);
		String finalText = textGenerated.substring(0, j);
		if (j > 60 && j < 70 && finalText.charAt(finalText.length() - 1) == ' ') {
			System.out.println(finalText);
			return;
		}
		if (j <= 60) {
			System.out.println(finalText);
			return;
		} else {
			int numChars = 0;
			for (int l = 0; l < finalText.length() + 1; l++) {
				if (numChars >= 60) {
					if (finalText.charAt(l - 1) == ' ') {
						System.out.println(finalText.substring(l - numChars, l));
						numChars = 0;
					} else {
						if (l + 1 == finalText.length()) {
							System.out.println(finalText.substring(l - numChars));
							return;
						}
					}
				} else {
					if (l + 1 == finalText.length()) {
						System.out.println(finalText.substring(l - numChars));
						return;
					}
				}
				numChars++;
			}
		}
	}

	private StringBuffer generateText(int j, String startingNgram) {
		Random ranNum = new Random();
		StringBuffer textGenerated = new StringBuffer();
		textGenerated.append(startingNgram);
		String currentNgram = startingNgram;
		for (int k = 0; k < j; k++) {
			int randomNum = ranNum.nextInt(allNgrams.get(currentNgram).size());
			String nextChar = allNgrams.get(currentNgram).get(randomNum) + "";
			currentNgram = currentNgram.substring(1) + nextChar;
			textGenerated.append(nextChar);
		}
		return textGenerated;
	}

}