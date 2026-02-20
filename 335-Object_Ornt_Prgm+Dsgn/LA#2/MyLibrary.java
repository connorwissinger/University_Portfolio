
/*
 * Authors: Bushra Hakami (UA: bushrahakami) and Arsha Wissinger (UA: arshawissinger)
 * Class MyLibrary:
 * This class is designed to act as our view, implementing our main method.
 * Encapsulation is maintained by not having any returns or parameters in this class,
 * implementing well encapsulated classes Book and Management.
 */

import java.util.Scanner;

public class MyLibrary {

	/*
	 * Creates an instance of Management class and asks the user to input a command
	 * on a loop until the user uses the quit command to close the program.
	 */
	public static void main(String[] args) {

		Management manage = new Management();

		Scanner scanner = new Scanner(System.in);

		String input = "";

		while (!input.equals("quit")) {

			System.out.println(

					"Usable commands:\n -search\n -addBook\n -setToRead\n -rate\n -getBooks\n -suggestRead\n -addBooks\n -quit\n");

			System.out.println("What command would you like to use?\n");

			input = scanner.nextLine().trim().toLowerCase();

			if (input.equals("search")) {

				String searchType = "";

				System.out.println("search by:\n -title\n -author\n -rating");

				searchType = scanner.nextLine().trim().toLowerCase();

				if (searchType.equals("title")) {

					String searchTitle = "";

					System.out.print("Enter the title: ");

					searchTitle = scanner.nextLine().trim().toLowerCase();

					manage.searchTitle(searchTitle);

				} else if (searchType.equals("author")) {

					String searchAuthor = "";

					System.out.print("Enter the author: ");

					searchAuthor = scanner.nextLine().trim().toLowerCase();

					manage.searchAuthor(searchAuthor);

				} else if (searchType.equals("rating")) {

					String searchRating = "";

					System.out.print("Enter the rating[1-5]:\n ");

					searchRating = scanner.nextLine();

					manage.searchRating(Integer.parseInt(searchRating));

				}

			} else if (input.equals("addbook")) {

				String title = "";

				String author = "";

				System.out.print("Enter the book title: ");

				title = scanner.nextLine().trim();

				System.out.print("Enter the book author: ");

				author = scanner.nextLine().trim();

				manage.addBook(title, author);

			} else if (input.equals("settoread")) {

				String title = "";

				String author = "";

				System.out.print("Enter the book title: ");

				title = scanner.nextLine().trim().toLowerCase();

				System.out.print("Enter the book author: ");

				author = scanner.nextLine().trim().toLowerCase();

				manage.setToRead(title, author);

			} else if (input.equals("rate")) {

				String title = "";

				String author = "";

				System.out.println("Enter the book title: ");

				title = scanner.nextLine().trim().toLowerCase();

				System.out.println("Enter the book author: ");

				author = scanner.nextLine().trim().toLowerCase();

				manage.rate(title, author);

			} else if (input.equals("getbooks")) {

				String searchType = "";

				System.out.println("Get by:\n -title\n -author\n -read\n -unread");

				searchType = scanner.nextLine().trim().toLowerCase();

				if (searchType.equals("title")) {

					manage.getBookTitle();

				} else if (searchType.equals("author")) {

					manage.getBookAuthor();

				} else if (searchType.equals("read")) {

					manage.getBookRead();

				} else if (searchType.equals("unread")) {

					manage.getBookUnread();

				}

			} else if (input.equals("suggestread")) {

				manage.suggestRead();

			} else if (input.equals("addbooks")) {

				String filename = "";

				System.out.println("Enter the file name: ");

				filename = scanner.nextLine().trim();

				manage.addBooks(filename);

			} else if (!input.equals("quit")) {

				System.out.println("Command not recognized.");

			}

		}

		scanner.close();

	}

}
