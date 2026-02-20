// Authors - Professor Lotz & Arsha Wissinger
// This file Trie.java is used to create a trie structure used for quick word and character retrieval

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class Trie {
	private Node root;// root node of the trie

	// constructor for an empty Trie
	public Trie() {
		this.root = new Node();
	}

	// constructor that builds a Trie from a file
	public Trie(String fn) {
		this();
		this.build(fn);
	}

	/*
	 * search method for a specific word if the word is not in the trie, return
	 * null; if the word is in the trie, return a list of all the locations where
	 * the word exists; the elements in the list are 2-element arrays where the
	 * first element is the Line # and the second element is the Word #
	 */
	public ArrayList<int[]> get(String word) {
		Node curr = root;
		for (int i = 0; i < word.length(); i++) {
			if (i < word.length() - 1) {
				if (curr.children.containsKey(word.substring(i, i + 1))) {
					curr = curr.children.get(word.substring(i, i + 1));
				} else {
					return null;
				}
			} else {
				if (curr.children.containsKey(word.substring(i))) {
					curr = curr.children.get(word.substring(i));
					curr = curr.children.get("END");
				} else {
					return null;
				}
			}
		}
		return curr.locs;
	}

	/*
	 * return a list of all the words in the trie that share the given prefix;
	 * return null if the prefix does not exist in the trie do not return duplicates
	 */
	public ArrayList<String> getAll(String prefix) {
		ArrayList<String> answer = new ArrayList<String>();
		Node curr = root;
		// this loop will index to the last char in the prefix and set that node to curr
		for (int i = 0; i < prefix.length(); i++) {
			if (i < prefix.length() - 1) {
				if (curr.children.containsKey(prefix.substring(i, i + 1))) {
					curr = curr.children.get(prefix.substring(i, i + 1));
				} else {
					return null;
				}
			} else {
				if (curr.children.containsKey(prefix.substring(i))) {
					curr = curr.children.get(prefix.substring(i));
				} else {
					return null;
				}
			}
		}
		// this loop checks if our prefix splits into different paths (a node has
		// multiple children) in which case it calls the helper function, or otherwise
		// indexes to the end of the string and appends it to the ArrayList.
		int x = 0;
		String temp = prefix;
		while (x == 0 && curr.val != "END") {
			Object[] keySet = curr.children.keySet().toArray();
			// if our node has multiple children
			if (keySet.length > 1) {
				x = 1;
				Node tempCurr = curr;
				for (int i = 0; i < keySet.length; i++) {
					String tStr = (String) keySet[i];
					curr = curr.children.get(tStr);
					if (curr.val != "END") {
						String tempHelper = temp + curr.val;
						answer.add(getAllHelper(curr, tempHelper, answer));
						curr = tempCurr;
					} else {
						answer.add(temp);
					}
				}
				// if our node has one child
			} else {
				String tStr = (String) keySet[0];
				curr = curr.children.get(tStr);
				if (curr.val != "END") {
					temp += curr.val;
				}
			}
		}
		if (x == 0) {
			answer.add(temp);
		}
		return answer;
	}

	// This helper method takes a node, a string (containing the string we will
	// build), and the ArrayList containing the string answers we are building
	private String getAllHelper(Node curr, String ansStr, ArrayList<String> answer) {
		Object[] keySet = curr.children.keySet().toArray();
		Node tempCurr = curr;
		// if our node has multiple children and needs different recursive calls
		if (keySet.length > 1) {
			for (int i = 0; i < keySet.length; i++) {
				String tStr = (String) keySet[i];
				curr = curr.children.get(tStr);
				if (curr == null) {
					return null;
				} else if (curr.val.equals("END")) {
					return ansStr;
				}
				ansStr += curr.val;
				answer.add(getAllHelper(curr, ansStr, answer));
				curr = tempCurr;
			}
			// if our node only has one child
		} else if (keySet.length == 1) {
			String tStr = (String) keySet[0];
			curr = curr.children.get(tStr);
			if (curr == null) {
				return null;
			} else if (curr.val.equals("END")) {
				return ansStr;
			}
			ansStr += curr.val;
			ansStr = getAllHelper(curr, ansStr, answer);
		}
		return ansStr;
	}

	/*
	 * build the trie from a file
	 */
	private void build(String fn) {
		int lineNum = 1;
		BufferedReader reader;
		try {
			reader = new BufferedReader(new FileReader(fn));
			String line = reader.readLine();
			while (line != null) {
				processLine(lineNum, line);
				line = reader.readLine();
				lineNum++;
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/*
	 * put a new word into the trie; int[] loc: a 2-element array where the first
	 * element is the Line # and the second element is the Word #; indexing starts
	 * at 1
	 */
	private void put(String word, int[] loc) {
		Node curr = root;
		for (int i = 0; i < word.length(); i++) {
			if (i < word.length() - 1) {
				if (curr.children.containsKey(word.substring(i, i + 1))) {
					curr = curr.children.get(word.substring(i, i + 1));
				} else {
					Node temp = new Node();
					temp.val = word.substring(i, i + 1);
					curr.children.put(word.substring(i, i + 1), temp);
					curr = curr.children.get(word.substring(i, i + 1));
				}
			} else {
				if (curr.children.containsKey(word.substring(i))) {
					curr = curr.children.get(word.substring(i));

					if (curr.children.containsKey("END")) {
						curr = curr.children.get("END");
						curr.locs.add(loc);
					} else {
						Node temp = new Node("END");
						curr.children.put("END", temp);
						curr = curr.children.get("END");
						curr.locs = new ArrayList<int[]>();
						curr.locs.add(loc);
					}

				} else {
					Node temp = new Node(word.substring(i));
					curr.children.put(word.substring(i), temp);
					curr = curr.children.get(word.substring(i));
					temp = new Node("END");
					curr.children.put("END", temp);
					curr = curr.children.get("END");
					curr.locs = new ArrayList<int[]>();
					curr.locs.add(loc);
				}
			}
		}
	}

	/*
	 * helper method for building the trie; processes a line from the file
	 */
	private void processLine(int lineNum, String line) {
		String[] words = line.split(" ");
		int wordNum = 1;
		while (wordNum <= words.length) {
			this.put(words[wordNum - 1], new int[] { lineNum, wordNum });
			wordNum++;
		}
	}

	/*
	 * private Node class
	 */
	private class Node {
		String val; // the character value int he node
		ArrayList<int[]> locs; // list of the (Line, Word) locations of the given word; use this only at the
								// end of a word
		HashMap<String, Node> children; // maps characters (as Strings) to children Nodes in order to easily find the
										// next node in the path

		// basic constructor
		Node() {
			this.val = null;
			this.locs = null;
			this.children = new HashMap<String, Node>();
		}

		// constructure if the node has a character value (note that some do not)
		Node(String val) {
			this();
			this.val = val;
		}
	}
}
