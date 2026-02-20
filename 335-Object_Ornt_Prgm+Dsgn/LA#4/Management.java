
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
	public List<Book> searchTitle(String title) {
            
                List<Book> searchBooks = new ArrayList<>();

		for (Book book : library) {

			if (title.toLowerCase().trim().equals(book.getTitle().toLowerCase())) {
                            
                                searchBooks.add(book);

			}

		}
                
                return searchBooks;

	}

	/*
	 * Searches for a book object using a book author, prints out books with the
	 * given author. Parameters: author: author of the book
	 */
	public List<Book> searchAuthor(String author) {
            
                List<Book> searchBooks = new ArrayList<>();

		for (Book book : library) {

			if (author.toLowerCase().trim().equals(book.getAuthor().toLowerCase())) {

				searchBooks.add(book);
                                
			}

		}
                
                return searchBooks;

	}

	/*
	 * Searches for a book object using a book rating, prints out books with the
	 * given rating. Parameters: rating: rating of the book
	 */
	public List<Book> searchRating(int rating) {
            
                 List<Book> searchBooks = new ArrayList<>();

		for (Book book : library) {

			if (rating == book.getRating()) {

				searchBooks.add(book);
                                
			}

		}
                
                return searchBooks;

	}

	/*
	 * Adds a book to the library arrayList using a book title and author.
	 * Parameters: title: title of the book author: author of the book
	 */
	public void addBook(String title, String author) {

		library.add(new Book(title, author));

	}

	/*
	 * Sets a book's read value to true. Parameters: title: title of the book
	 */
	public int setToRead(String title, String author) {

		for (Book book : library) {

			if (title.toLowerCase().trim().equals(book.getTitle().toLowerCase())
					&& author.toLowerCase().trim().equals(book.getAuthor().toLowerCase())) {

				book.setRead();
                                
                                return 1;

			}

		}
                
                return 0;

	}
        

	/*
	 * Sets the rating of a book to the integer value input by the user. Parameters:
	 * title: title of the book
	 */
	public Book rate(String title, String author) {

		for (Book book : library) {

			if (title.toLowerCase().trim().equals(book.getTitle().toLowerCase())
					&& author.toLowerCase().trim().equals(book.getAuthor().toLowerCase())) {

				return book;

			} 
		}
                
                return null;

	}

	/*
	 * Prints every book in the library sorted by title.
	 */
	public List<Book> getBookTitle() {

		Collections.sort(library, Comparator.comparing(Book::getTitle));
                
                return library;

	}

	/*
	 * Prints every book in the library sorted by author.
	 */
	public List<Book> getBookAuthor() {

		Collections.sort(library, Comparator.comparing(Book::getAuthor));
                
                return library;

	}

	/*
	 * Prints every read book in the library.
	 */
	public List<Book> getBookRead() {
            
                List<Book> readBooks = new ArrayList<>();

		for (Book book : library) {

			if (book.getRead()) {

				readBooks.add(book);

			}

		}
                
                return readBooks;

	}

	/*
	 * Prints every unread book in the library.
	 */
	public List<Book> getBookUnread() {
            
                List<Book> unReadBooks = new ArrayList<>();

		for (Book book : library) {

			if (!book.getRead()) {

				unReadBooks.add(book);

			}

		}
                
                return unReadBooks;

	}

	/*
	 * Suggests a random unread book to read, if all books have been read, prints
	 * "All books have been read!".
	 */
	public Book suggestRead() {

		List<Book> unReadBook = new ArrayList<>();

		for (Book book : library) {

			if (!book.getRead()) {

				unReadBook.add(book);

			}

		}

		if (unReadBook.isEmpty()) {
                    
                        return null;

		} else {

			Random r = new Random();

			Book randomBook = unReadBook.get(r.nextInt(unReadBook.size()));
                        
                        return randomBook;

		}

	}

	/*
	 * Takes a filename input and adds all of the books from the file to the book
	 * library. Parameters: String filename: the name of a file.
	 */
	public int addBooks(String filename) {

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
                        
                        return 1;
			

		} catch (FileNotFoundException e) {
                    
                        return -1;

		}

	}

}
