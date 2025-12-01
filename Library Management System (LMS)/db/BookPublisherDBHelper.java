package db;
import java.util.*;
import models.*;

public class BookPublisherDBHelper {
	DataBase db;
	
	public BookPublisherDBHelper() {
		db = new DataBase();
		db.bookPublisherData = new HashMap<>();
		// Seeding Data
		Seeder seed = new Seeder();
		for(BookPublisher publisher: seed.seedPublisher()) {
			addPublisher(publisher);
		}
	}
	
	public ArrayList<BookPublisher> getMatchingPublisher(String name) {
		ArrayList<BookPublisher> filteredData = new ArrayList<>();
		if(db.bookPublisherData.isEmpty()) {
			return filteredData;
		}
		for(BookPublisher publisher: db.bookPublisherData.values()) {
			if(publisher.name().contains(name)) {
				filteredData.add(publisher);
			}
		}
		return filteredData;
	}

	public BookPublisher getPublisher(int publisherId) {
		return db.bookPublisherData.get(publisherId);
	}
	
	public boolean addPublisher(BookPublisher publisher) {
		if(db.bookPublisherData.containsKey(publisher.id())) {
			return false;
		}
		db.bookPublisherData.put(publisher.id(), publisher);
		return true;
	}
}