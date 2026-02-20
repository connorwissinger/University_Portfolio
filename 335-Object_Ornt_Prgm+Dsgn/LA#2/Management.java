
/*
 * Authors: Bushra Hakami (UA: bushrahakami) and Arsha Wissinger (UA: arshawissinger)
 * Class Management:
 * This class is designed to act as our controller, using methods such as
 * searchTitle, addBook, setToRead, rate, and suggestRead.
 * Encapsulation is well maintained in this class by initializing the library and scanner to private,
 * along with not allowing any escaping references and having every method set to void, meaning we can't
 * return any references to anything such as our library, maintaining proper encapsulation.
 * Instance Variables:
 * List<Book> library: arrayList of book objects
 * Scanner scanner: scanner used to iterate over a text file.
 */

import java.util.List;

import java.util.ArrayList;

import java.util.Scanner;

import java.io.File;

import java.io.FileNotFoundException;

import java.util.Random;

import java.util.Collections;

import java.util.Comparator;

public class Management {

	private List<Book> library;

	private Scanner scanner = new Scanner(System.in);

	/*
	 * Management constructor creates a new arrayList for our list of Book objects
	 */
	public Management() {

		this.library = new ArrayList<>();

	}

	/*
	 * Searches for a book object using a book title, prints out books with the
	 * given title. Parameters: title: title of the book
	 */
	public void searchTitle(String title) {

		for (Book book : library) {

			if (title.toLowerCase().trim().equals(book.getTitle().toLowerCase())) {

				System.out.println(book);

			}

		}

	}

	/*
	 * Searches for a book object using a book author, prints out books with the
	 * given author. Parameters: author: author of the book
	 */
	public void searchAuthor(String author) {

		for (Book book : library) {

			if (author.toLowerCase().trim().equals(book.getAuthor().toLowerCase())) {

				System.out.println(book);

			}

		}

	}

	/*
	 * Searches for a book object using a book rating, prints out books with the
	 * given rating. Parameters: rating: rating of the book
	 */
	public void searchRating(int rating) {

		for (Book book : library) {

			if (rating == book.getRating()) {

				System.out.println(book);

			}

		}

	}

	/*
	 * Adds a book to the library arrayList using a book title and author.
	 * Parameters: title: title of the book author: author of the book
	 */
	public void addBook(String title, String author) {

		library.add(new Book(title, author));

		System.out.println("The book has been added!\n");

	}

	/*
	 * Sets a book's read value to true. Parameters: title: title of the book
	 */
	public void setToRead(String title, String author) {

		for (Book book : library) {

			if (title.toLowerCase().trim().equals(book.getTitle().toLowerCase())
					&& author.toLowerCase().trim().equals(book.getAuthor().toLowerCase())) {

				book.setRead();

				System.out.println("The book has been marked as read!\n");

			}

		}

	}

	/*
	 * Sets the rating of a book to the integer value input by the user. Parameters:
	 * title: title of the book
	 */
	public void rate(String title, String author) {

		for (Book book : library) {

			if (title.toLowerCase().trim().equals(book.getTitle().toLowerCase())
					&& author.toLowerCase().trim().equals(book.getAuthor().toLowerCase())) {

				System.out.println("Please enter a rating from 1 to 5.\n");

				int rating = Integer.parseInt(scanner.nextLine());

				book.setRating(rating);

				System.out.println("Book rating has been updated!\n");

			} else {
				System.out.println("The book was not found!\n");
			}
		}

	}

	/*
	 * Prints every book in the library sorted by title.
	 */
	public void getBookTitle() {

		Collections.sort(library, Comparator.comparing(Book::getTitle));

		for (Book book : library) {

			System.out.println(book);

		}

	}

	/*
	 * Prints every book in the library sorted by author.
	 */
	public void getBookAuthor() {

		Collections.sort(library, Comparator.comparing(Book::getAuthor));

		for (Book book : library) {

			System.out.println(book);

		}

	}

	/*
	 * Prints every read book in the library.
	 */
	public void getBookRead() {

		for (Book book : library) {

			if (book.getRead()) {

				System.out.println(book);

			}

		}

	}

	/*
	 * Prints every unread book in the library.
	 */
	public void getBookUnread() {

		for (Book book : library) {

			if (!book.getRead()) {

				System.out.println(book);

			}

		}

	}

	/*
	 * Suggests a random unread book to read, if all books have been read, prints
	 * "All books have been read!".
	 */
	public void suggestRead() {

		List<Book> unReadBook = new ArrayList<>();

		for (Book book : library) {

			if (!book.getRead()) {

				unReadBook.add(book);

			}

		}

		if (unReadBook.isEmpty()) {

			System.out.println("All books have been read!\n");

		} else {

			Random r = new Random();

			Book randomBook = unReadBook.get(r.nextInt(unReadBook.size()));

			System.out.println(randomBook);

		}

	}

	/*
	 * Takes a filename input and adds all of the books from the file to the book
	 * library. Parameters: String filename: the name of a file.
	 */
	public void addBooks(String filename) {

		File inputFile = new File(filename);

		try (Scanner inputFileScanner = new Scanner(inputFile)) {

			if (inputFileScanner.hasNextLine()) {

				inputFileScanner.nextLine();

			}

			while (inputFileScanner.hasNextLine()) {

				String line = inputFileScanner.nextLine();

				String[] lineDetails = line.split(";");

				if (lineDetails.length == 2) {

					String title = lineDetails[0].trim();

					String author = lineDetails[1].trim();

					library.add(new Book(title, author));

				} else {

					System.out.println("Line Not Valid: " + line + "\n"
							+ "Valid line should have title before author. Title and author must be separated by a semicolon(;)\n");
				}
			}
			System.out.println("You added the books successfully!\n");

		} catch (FileNotFoundException e) {

			System.out.println("File not found.\n");

		}

	}

}
