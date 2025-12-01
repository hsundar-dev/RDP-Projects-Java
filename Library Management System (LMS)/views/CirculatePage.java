package views;
import utils.*;
import models.*;
import java.util.*;
import controllers.*;

public class CirculatePage {	
	UserController userControl;
	BookController bookControl;
	CirculateBookController circulationControl;

	final int MAXBOOKCANHOLD = 5;

	public CirculatePage(CirculateBookController circulationControl, BookController bookControl, UserController userControl) {
		this.circulationControl = circulationControl;
		this.bookControl = bookControl;
		this.userControl = userControl;
	}

	private void checkAvailablity() {
		int bookId = Input.getInt("Enter the book Id");
		if(circulationControl.checkBookAvailablity(bookId)) {
			Output.showInfoMessage("Book Not Available Yet");
		} else {
			Output.showSuccessMessage("Book is Available");
		}
	}

	public void issueBook() {
		int bookId;
		while(true) {
			bookId= Input.getInt("Enter the book Id");
			if(confirmBookId(bookId)) {
				break;
			} else {
				Output.showWarningMessage("Try Again! Or Else Cancel");
				if(!Input.askContinueInput()) {
					return;
				}
			}
		}

		String userCollegeId;
		while(true) {
			userCollegeId = Input.getString("Enter the user College Id");
			if(confirmUserCollegeId(userCollegeId)) {
				break;
			} else {
				Output.showWarningMessage("Try Again! Or Else Cancel");
				if(!Input.askContinueInput()) {
					return;
				}
			}
		}

		Library lib = new Library(bookId, userCollegeId);
		circulationControl.issueBook(lib);

		Output.showSuccessMessage("Book issued successfully");
	}

	public boolean confirmBookId(int bookId) {
		if(!bookControl.checkIfExist(bookId)) {
			Output.showErrorMessage("Sorry! No book in this ID");
			return false;
		} else if(circulationControl.checkBookAvailablity(bookId)) {
			Output.showWarningMessage("This Book is already hold by someone");
			return false;
		} else {
			return true;
		}
	}

	public boolean confirmUserCollegeId(String userCollegeId) {
		if(!userControl.checkIfExist(userCollegeId)) {
			Output.showErrorMessage("Sorry! No User in this ID");
			return false;
		} else if(circulationControl.getBooksHoldByUser(userCollegeId).size() > MAXBOOKCANHOLD) {
			Output.showWarningMessage("Sorry This user alrady have more than "+MAXBOOKCANHOLD+" books");
			return false;
		} else {
			Output.showInfoMessage("Confirm the User Please");
			Output.showN(userControl.getUser(userCollegeId).toString());
			if(Input.askContinueInput()) {
				return true;
			} else {
				return false;
			}
		}
	}

	public void returnBook() {
		int bookId;

		while(true) {
			bookId= Input.getInt("Enter the book Id");
			boolean flag = false;
			if(!bookControl.checkIfExist(bookId)) {
				Output.showErrorMessage("Sorry! No book in this ID");
				flag = true;
			} else if(!circulationControl.checkBookAvailablity(bookId)) {
				Output.showWarningMessage("This Book is Not entried yet");
				flag = true;
			} else {
				break;
			}
			if(flag) {
				Output.showWarningMessage("Try Again! Or Else Cancel");
				if(!Input.askContinueInput()) {
					return;
				}
			}
		}

		String userCollegeId = circulationControl.getUserCollegeId(bookId);
		if(!userControl.checkIfExist(userCollegeId)) {
			Output.showErrorMessage("Sorry! No User in this ID");
			return;
		}

		Output.showInfoMessage("Confirm the User Please");
		Output.showN(userControl.getUser(userCollegeId).toString());
		
		circulationControl.returnBook(bookId);

		Output.showSuccessMessage("Book Returned Successfully");
	}

	public void getBooksGotByUser() {
		String userCollegeId = Input.getString("Enter the user College Id");
		if(!userControl.checkIfExist(userCollegeId)) {
			Output.showErrorMessage("Sorry! No User in this ID");
			return;
		}

		ArrayList<Library> booksByUser = circulationControl.getBooksHoldByUser(userCollegeId);

		if(booksByUser.isEmpty()) {
			Output.showWarningMessage("No Books Hold by this user");
		}

		for(Library library: booksByUser) {
			showOneBook(bookControl.getBook(library.getBookId()));
			Output.show(" . ");
			Output.show(library.getIssuedDateInString());
			Output.show(" . ");
			if(library.isUnderDueDate()) {
				Output.showSuccessMessage(library.getDueDateInString());
			} else {
				Output.showErrorMessage(library.getDueDateInString());
			}
			Output.showN("");
		}
	}

	public void showOneBook(Book book) {
		String id = String.valueOf(book.id());
		String isbn = book.isbn();
		String title = book.title();
		String author = bookControl.getAuthor(book.authorId()).name();
		String publisher = bookControl.getPublisher(book.publisherId()).name();
		String genere = book.genere().name().toLowerCase();
		int price = book.price();

		Output.showF(
        	"%-3s | %-16s | %-40s | %-20s | %-20s | %-10s | %d ₹",
        	id, isbn, title, author, publisher, genre, price
    	);
	}

	public void showOneLibEntry(Library lib) {
		User user = userControl.getUser(lib.getUserCollegeId());
		Output.show(user.toString());
		Book book = bookControl.getBook(lib.getBookId());
		showOneBook(book);
		Output.show(" . ");
		Output.show(lib.getIssuedDateInString());
		Output.show(" . ");
		if(lib.isUnderDueDate()) {
			Output.showSuccessMessage(lib.getDueDateInString());
		} else {
			Output.showErrorMessage(lib.getDueDateInString());
		}
	}

	public void getUserHavingTheBook() {
		int bookId;

		while(true) {
			bookId= Input.getInt("Enter the book Id");
			boolean flag = false;
			if(!bookControl.checkIfExist(bookId)) {
				Output.showErrorMessage("Sorry! No book in this ID");
				flag = true;
			} else if(!circulationControl.checkBookAvailablity(bookId)) {
				Output.showWarningMessage("This Book is Not entried yet");
				flag = true;
			} else {
				break;
			}
			if(flag) {
				Output.showWarningMessage("Try Again! Or Else Cancel");
				if(!Input.askContinueInput()) {
					return;
				}
			}
		}

		String userCollegeId = circulationControl.getUserCollegeId(bookId);
		if(!userControl.checkIfExist(userCollegeId)) {
			Output.showErrorMessage("Sorry! No User in this ID");
			return;
		}

		Output.show(userControl.getUser(userCollegeId).toString());
		Output.show(" . ");
		Library library = circulationControl.getLibraryData(bookId);
		Output.showN(library.getIssuedDateInString());
		Output.show(" . ");
		if(library.isUnderDueDate()) {
			Output.showSuccessMessage(library.getDueDateInString());
		} else {
			Output.showErrorMessage(library.getDueDateInString());
		}
		Output.showN("");
	}

	public void getAllBookEntries() {
		ArrayList<Library> allEntries = circulationControl.getAllBookEntries();
		for(Library lib: allEntries) {
			showOneLibEntry(lib);
			Output.showN("");
		}
	}

	public void getDueBookEntries() {
		ArrayList<Library> allEntries = circulationControl.getAllBookEntries();
		for(Library lib: allEntries) {
			if(!lib.isUnderDueDate()) {
				showOneLibEntry(lib);
				Output.showN("");
			}
		}
	}

	public void circulateMainPage() {
		while(true) {
			Output.showN("\nCirculate Page Menu");
			int choice = Input.getMenuInput(
				"Check Availablity",
				"Issue Book",
				"Return Book",
				"Get Books Got By User",
				"Get User Having Book",
				"Get All Book Entries",
				"Get All Book Crossed Due Date"
			);

			if(choice == 0) return;

			switch(choice) {
				case 1 -> checkAvailablity();
				case 2 -> issueBook();
				case 3 -> returnBook();
				case 4 -> getBooksGotByUser();
				case 5 -> getUserHavingTheBook();
				case 6 -> getAllBookEntries();
				case 7 -> getDueBookEntries();
			}
		}
	}
}