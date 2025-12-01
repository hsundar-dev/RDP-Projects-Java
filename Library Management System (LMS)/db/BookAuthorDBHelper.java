package db;
import models.*;
import java.util.*;

public class BookAuthorDBHelper {
	DataBase db;
	
	public BookAuthorDBHelper() {
		db = new DataBase();
		db.bookAuthorData = new HashMap<>();
		// Data Seeding
		Seeder seed = new Seeder();
		for(BookAuthor author: seed.seedAuthor()) {
			addAuthor(author);
		}
	}
	
	public ArrayList<BookAuthor> getMatchingAuthor(String name) {
		ArrayList<BookAuthor> filteredData = new ArrayList<>();
		for(BookAuthor author: db.bookAuthorData.values()) {
			if(author.name().contains(name)) {
				filteredData.add(author);
			}
		}
		return filteredData;
	}

	public BookAuthor getAuthor(int authorId) {
		return db.bookAuthorData.get(authorId);
	}
	
	public boolean addAuthor(BookAuthor author) {
		if(db.bookAuthorData.containsKey(author.id())) {
			return false;
		}
		db.bookAuthorData.put(author.id(), author);
		return true;
	}
}