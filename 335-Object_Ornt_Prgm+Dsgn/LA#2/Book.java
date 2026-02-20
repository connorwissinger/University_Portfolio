/*
 * Authors: Bushra Hakami (UA: bushrahakami) and Arsha Wissinger (UA: arshawissinger)
 * Class Book:
 * This class is designed to act as our model, using methods such as
 * setRating, setRead, and getters for instance variables title, author, rating and read.
 * Encapsulation is maintained through having every instance variable set to private along with
 * no escaping references through any of our methods, all of the getters are for primitive data types.
 * Instance Variables:
 * String title: the title of a book
 * String author: the author of a book
 * int rating: the rating of a book
 * String read: true if book has been read, false otherwise
 */

public class Book {

	private String title;

	private String author;

	private int rating;

	private boolean read;

	/*
	 * Book constructor
	 * Parameters:
	 * title: title of the book
	 * author: author of the book
	 */
	public Book(String title, String author) {

		this.title = title;

		this.author = author;

		this.rating = 0;

		this.read = false;

	}

	/*
	 * Getter for title
	 * Returns:
	 * title: title of the book
	 */
	public String getTitle() {

		return title;

	}

	/*
	 * Getter for author
	 * Returns:
	 * author: author of the book
	 */
	public String getAuthor() {

		return author;

	}

	/*
	 * Getter for rating
	 * Returns:
	 * rating: the rating of the book
	 */
	public int getRating() {

		return rating;

	}

	/*
	 * Getter for read
	 * Returns:
	 * read: the read status of the book
	 */
	public boolean getRead() {

		return read;

	}

	/*
	 * Setter for rating
	 * Parameters:
	 * rating: the rating of the book
	 */
	public void setRating(int rating) {

		if (rating >= 1 && rating <= 5) {

			this.rating = rating;

		}

	}

	/*
	 * Setter for read
	 * sets the book object's read value to true
	 */
	public void setRead() {

		this.read = true;

	}

	@Override
	/*
	 * Returns a string representation of an object
	 */
	public String toString() {

		return "Title: " + title + ", Author: " + author + ", Rating: " + rating + "\n";

	}

}
