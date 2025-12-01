package db;
import models.*;
import java.util.*;

public class BookDBHelper {
	DataBase db;
	
	public BookDBHelper() {
		this.db = new DataBase();
		db.bookData = new HashMap<>();
		// Seeding Data
		Seeder seed = new Seeder();
		for(Book book: seed.seedBook()) {
			addBookData(book);
		}
	}
	
	public boolean addBookData(Book book) {
		if(db.bookData.containsKey(book.id())) {
			return false;
		}
		db.bookData.put(book.id(), book);
		return true;
	}
	
	public Book getBook(int bookId) {
		if(db.bookData.containsKey(bookId)) {
			return db.bookData.get(bookId);
		}
		return null;
	}

	public ArrayList<Book> getAllData() {
		return new ArrayList<>(db.bookData.values());
	}
	
	public Book deleteBook(int bookId) {
		if(db.bookData.containsKey(bookId)) {
			return db.bookData.remove(bookId);
		}
		return null;
	}
	
	public boolean checkIfExist(int bookId) {
		return db.bookData.containsKey(bookId);
	}
}