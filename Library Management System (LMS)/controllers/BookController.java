package controllers;
import java.util.*;
import models.*;
import db.*;

public class BookController {
	BookDBHelper bookHelper;
	BookAuthorDBHelper authorHelper;
	BookPublisherDBHelper publisherHelper;

	public BookController() {
		bookHelper = new BookDBHelper();
		authorHelper = new BookAuthorDBHelper();
		publisherHelper = new BookPublisherDBHelper();
	}

	public ArrayList<BookAuthor> getAuthor(String name) {
		return authorHelper.getMatchingAuthor(name);
	}

	public BookAuthor getAuthor(int authorId) {
		return authorHelper.getAuthor(authorId);
	}

	public int addAuthor(String name) {
		BookAuthor author = new BookAuthor(name);
		authorHelper.addAuthor(author);
		return author.id();
	}

	public ArrayList<BookPublisher> getPublisher(String name) {
		return publisherHelper.getMatchingPublisher(name);
	}

	public BookPublisher getPublisher(int publisherId) {
		return publisherHelper.getPublisher(publisherId);
	}

	public int addPublisher(String name) {
		BookPublisher publisher = new BookPublisher(name);
		publisherHelper.addPublisher(publisher);
		return publisher.id();
	}

	public ArrayList<Book> getAllBooks() {
		return bookHelper.getAllData();
	}

	public Book getBook(int bookId) {
		return bookHelper.getBook(bookId);
	}

	public boolean addBook(Book newBook) {
		return bookHelper.addBookData(newBook);
	}

	public boolean checkIfExist(int bookId) {
		return bookHelper.checkIfExist(bookId);
	}
}