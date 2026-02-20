
/*
 * Authors: Bushra Hakami (UA: bushrahakami) and Arsha Wissinger (UA: arshawissinger)
 * Class MyLibrary:
 * This class is designed to act as our view, implementing our main method.
 * Encapsulation is maintained by not having any returns or parameters in this class,
 * implementing well encapsulated classes Book and Management.
 */

import java.util.List;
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
					
                                        List<Book> searchedBook = manage.searchTitle(searchTitle);
                                        
                                        if (!searchedBook.isEmpty()){
                                            
                                            for (Book book : searchedBook) {
                                                
                                                System.out.println(book);
                                            
                                            }
                                        
                                        }
                                        
                                        else{
                                            
                                            System.out.println("Books Not Found For Given Title!");
                                            
                                        }

				} else if (searchType.equals("author")) {

					String searchAuthor = "";

					System.out.print("Enter the author: ");

					searchAuthor = scanner.nextLine().trim().toLowerCase();

					 List<Book> searchedBook = manage.searchAuthor(searchAuthor);
                                        
                                        if (!searchedBook.isEmpty()){
                                            
                                            for (Book book : searchedBook) {
                                                
                                                System.out.println(book);
                                            
                                            }
                                        
                                        }
                                        
                                        else{
                                            
                                            System.out.println("Books Not Found For Given Author!");
                                            
                                        }

				} else if (searchType.equals("rating")) {

					String searchRating = "";

					System.out.print("Enter the rating[1-5]:\n ");

					searchRating = scanner.nextLine();

					List<Book> searchedBook = manage.searchRating(Integer.parseInt(searchRating));
                                        
                                        if (!searchedBook.isEmpty()){
                                            
                                            for (Book book : searchedBook) {
                                                
                                                System.out.println(book);
                                            
                                            }
                                        
                                        }
                                        
                                        else{
                                            
                                            System.out.println("Books Not Found For Given Rating!");
                                            
                                        }
                                        
				}

			} else if (input.equals("addbook")) {

				String title = "";

				String author = "";

				System.out.print("Enter the book title: ");

				title = scanner.nextLine().trim();

				System.out.print("Enter the book author: ");

				author = scanner.nextLine().trim();

				manage.addBook(title, author);
                                
                                System.out.println("The book has been added!\n");

			} else if (input.equals("settoread")) {

				String title = "";

				String author = "";

				System.out.print("Enter the book title: ");

				title = scanner.nextLine().trim().toLowerCase();

				System.out.print("Enter the book author: ");

				author = scanner.nextLine().trim().toLowerCase();

				int setReadStatus = manage.setToRead(title, author);
                                
                                if (setReadStatus == 1){
                                   
                                    System.out.println("The book has been marked as read!\n");
                                
                                }

                                else{
                                   
                                    System.out.println("Book Not Found!\n");
                                
                                }
                                
                                

			} else if (input.equals("rate")) {

				String title = "";

				String author = "";

				System.out.println("Enter the book title: ");

				title = scanner.nextLine().trim().toLowerCase();

				System.out.println("Enter the book author: ");

				author = scanner.nextLine().trim().toLowerCase();
                                
                                Book ratingBook = manage.rate(title, author);
                                
                                if (ratingBook == null) {
                                    System.out.println("The book was not found!\n");
                                }
                                else{
                                    System.out.println("Please enter a rating from 1 to 5.\n");
                                    try {
                                        int rating = Integer.parseInt(scanner.nextLine());
                                        if (rating < 1 || rating > 5) {
                                            System.out.println("Invalid rating. Must be Number and between 1 and 5.");
                                        }
                                        ratingBook.setRating(rating);

                                        System.out.println("Book rating has been updated!\n");
                                    }
                                    catch (Exception e){
                                        System.out.println("Invalid rating. Must be Number and between 1 and 5.");

                                    }
                                
                                }


			} else if (input.equals("getbooks")) {

				String searchType = "";

				System.out.println("Get by:\n -title\n -author\n -read\n -unread");

				searchType = scanner.nextLine().trim().toLowerCase();

				if (searchType.equals("title")) {

					List<Book> bookTitleLibrary = manage.getBookTitle();
                                        
                                        for (Book book : bookTitleLibrary) {

                                            System.out.println(book);

                                        }

				} else if (searchType.equals("author")) {

					List<Book> bookAuhorLibrary = manage.getBookAuthor();
                                        
                                        for (Book book : bookAuhorLibrary) {

                                            System.out.println(book);

                                        }

				} else if (searchType.equals("read")) {

					List<Book> bookReadLibrary = manage.getBookRead();
                                        
                                        for (Book book : bookReadLibrary) {

                                            System.out.println(book);

                                        }

				} else if (searchType.equals("unread")) {

					List<Book> bookUnreadLibrary = manage.getBookUnread();
                                        
                                        for (Book book : bookUnreadLibrary) {

                                            System.out.println(book);

                                        }

				}

			} else if (input.equals("suggestread")) {

				Book suggestedBook = manage.suggestRead();
                                
                                if (suggestedBook != null){
                                    
                                    System.out.println(suggestedBook);
                                   
                                }
                                else{
                                    
                                    System.out.println("All books have been read!\n");
                                
                                }

			} else if (input.equals("addbooks")) {

				String filename = "";

				System.out.println("Enter the file name: ");

				filename = scanner.nextLine().trim();

				int bookAddedStatus = manage.addBooks(filename);
                                
                                if (bookAddedStatus == 1){
                                    
                                    System.out.println("You added the books successfully!\n");
                                
                                }
                                
                                else if (bookAddedStatus == -1){
                                
                                    System.out.println("File not found.\n");
                                
                                }

			} else if (!input.equals("quit")) {

				System.out.println("Command not recognized.");

			}

		}

		scanner.close();

	}

}
