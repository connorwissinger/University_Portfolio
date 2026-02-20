import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class LA4_Test {

	@Test
	public void testBook() {
		Book book = new Book("test", "test");
		assertEquals(book.getTitle(), "test");
		assertEquals(book.getAuthor(), "test");
		book.setRating(5);
		assertEquals(book.getRating(), 5);
		book.setRead();
		assertEquals(book.getRead(), true);
		assertEquals(book.toString(), ("Title: " + book.getTitle() + "\n Author: " + book.getAuthor() + "\n Rating: "
				+ book.getRating() + "\n"));
	}

	@Test
	public void testManagementAddBooks() {
		Management management = new Management();
		management.addBooks("books.txt");
	}

	@Test
	public void testManagementSuggest() {
		Management management = new Management();
		management.addBook("test", "test");
		Book book = new Book("test", "test");
		ArrayList<Book> unreadBooks = new ArrayList<Book>();

		assertEquals(management.suggestRead().toString(), book.toString());
		unreadBooks.add(book);
		assertEquals(management.getBookUnread().toString(), unreadBooks.toString());
	}

	@Test
	public void testManagementSearch() {
		Management management = new Management();
		management.addBook("test", "test");
		Book book = new Book("test", "test");
		ArrayList<Book> readBooks = new ArrayList<Book>();

		book.setRead();
		management.setToRead("test", "test");
		management.rate("test", "test");
		readBooks.add(book);

		assertEquals(management.searchRating(0).toString(), readBooks.toString());
		assertEquals(management.searchTitle("test").toString(), readBooks.toString());
		assertEquals(management.searchAuthor("test").toString(), readBooks.toString());

		assertEquals(management.getBookRead().toString(), readBooks.toString());
		assertEquals(management.getBookAuthor().toString(), readBooks.toString());
		assertEquals(management.getBookTitle().toString(), readBooks.toString());
	}

	@Test
	public void testManagementThrows() {
		Management management = new Management();
		assertThrows(FileNotFoundException.class, () -> management.addBooks("NOT HERE"));
	}

	@Test
	public void testManagementNull() {
		Management management = new Management();
		assertEquals(management.suggestRead(), null);
		assertEquals(management.rate("not here", "not here"), null);
		assertEquals(management.setToRead("not here", "not here"), 0);
	}

}
