package controllers;
import java.util.*;
import models.*;
import db.*;

public class CirculateBookController {
	LibDBHelper libHelper;

	public CirculateBookController() {
		libHelper = new LibDBHelper();
	}

	public boolean checkBookAvailablity(int bookId) {
		return libHelper.checkIfExist(bookId);
	}

	public boolean issueBook(Library newLib) {
		return libHelper.addLibData(newLib);
	}

	public boolean returnBook(int bookId) {
		return libHelper.deleteLibData(bookId);
	}

	public String getUserCollegeId(int bookId) {
		return libHelper.getUserBasedOnBookId(bookId);
	}

	public ArrayList<Library> getBooksHoldByUser(String userCollegeId) {
		return libHelper.getLibDataBasedOnUser(userCollegeId);
	}

	public Library getLibraryData(int bookId) {
		return libHelper.getLibData(bookId);
	}

	public ArrayList<Library> getAllBookEntries() {
		return libHelper.getAllData();
	}
}