package views;
import utils.*;
import models.*;
import java.util.*;
import controllers.*;

public class BookPage {
	BookController bookControl;

	public BookPage(BookController bookControl) {
		this.bookControl = bookControl;
	}

	public void showAllTheBooks() {
		ArrayList<Book> allBooks = bookControl.getAllBooks();

		if(allBooks.isEmpty()) {
			Output.showWarningMessage("There are no books");
			return;
		}
		printBookHeader();
		Output.showN("");
		for(Book book: allBooks) {
			showOneBook(book);
		}
	}

	public void printBookHeader() {
		Output.showF(
        "%-3s | %-16s | %-40s | %-20s | %-20s | %-10s | %s\n",
        	"id", "isbn", "title", "author", "publisher", "genre", "price"
    	);
	}

	public void showOneBook(Book book) {
    String id = String.valueOf(book.id());
    String isbn = book.isbn();
    String title = book.title();
    String author = bookControl.getAuthor(book.authorId()).name();
    String publisher = bookControl.getPublisher(book.publisherId()).name();
    String genre = book.genere().name().toLowerCase();
    int price = book.price();

    Output.showF(
        "%-3s | %-16s | %-40s | %-20s | %-20s | %-10s | %d ₹\n",
        id, isbn, title, author, publisher, genre, price
    );
	}

	public int addOrGetAuthor() {
		String name = Input.getString("Enter the author name");
		ArrayList<BookAuthor> authors = bookControl.getAuthor(name);
		if(authors.isEmpty()) {
			return bookControl.addAuthor(name);
		}
		int count = 0;
		for(BookAuthor author: authors) {
			count++;
			Output.showN(count+" - "+author.name());
		}
		while(true) {
			int choice = Input.getInt("Enter your choice between (0 - to Create as New)");
			if(choice == 0) {
				return bookControl.addAuthor(name);
			} else if(choice >= 1 && choice <= count) {
				return authors.get(choice-1).id();
			} else {
				Output.showWarningMessage("Invalid Choice! Try Again");
			}
		}
	}

	public int addOrGetPublisher() {
		String name = Input.getString("Enter the publisher name");
		ArrayList<BookPublisher> publishers = bookControl.getPublisher(name);
		if(publishers.isEmpty()) {
			return bookControl.addPublisher(name);
		}
		int count = 0;
		for(BookPublisher publisher: publishers) {
			count++;
			Output.showN(count+" - "+publisher.name());
		}
		while(true) {
			int choice = Input.getInt("Enter your choice between (0 - to Create as New)");
			if(choice == 0) {
				return bookControl.addPublisher(name);
			} else if(choice >= 1 && choice <= count) {
				return publishers.get(choice-1).id();
			} else {
				Output.showWarningMessage("Invalid Choice! Try Again");
			}
		}
	}

	public void addBook() {
		Book newBook;
		Output.showWarningMessage("Enter the new Book Details Carefully");
		String isbn = Input.getString("Enter the book isbn no");
		String name = Input.getString("Enter the book title");
		int authorId = addOrGetAuthor();
		int publisherId = addOrGetPublisher();
		BookGenere genere = BookGenere.values()[Input.getEnumInput(BookGenere.values())];
		int price = Input.getInt("Enter the price");

		int copies = Input.getInt("Enter the number of copies");
		for(int i=0;i<copies;i++) {
			newBook = new Book(
				isbn,
				name,
				authorId,
				publisherId,
				genere,
				price
			);
			bookControl.addBook(newBook);
		}

		Output.showSuccessMessage("Books added Successfully");
	}

	public void bookMainMenu() {
		while(true) {
			Output.showN("\nBook Page Menu");
			int choice = Input.getMenuInput(
				"Add Book",
				"Show All Book"
			);

			if(choice == 0) return;

			switch(choice) {
				case 1 -> addBook();
				case 2 -> showAllTheBooks();
			}
		}
	}
}