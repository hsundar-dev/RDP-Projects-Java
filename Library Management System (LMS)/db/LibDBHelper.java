package db;
import models.*;
import java.util.*;


public class LibDBHelper {
	DataBase db;

	public LibDBHelper() {
		db = new DataBase();
		db.libData = new HashMap<>();
		// Data Seeding
		Seeder seed = new Seeder();
		for(Library lib: seed.seedLibrary()) {
			addLibData(lib);
		}
	}

	public boolean addLibData(Library library) {
		if(db.libData.containsKey(library.getBookId())) {
			return false;
		}
		db.libData.put(library.getBookId(), library);
		return true;
	}

	public Library getLibData(int bookId) {
		if(db.libData.containsKey(bookId)) {
			return db.libData.get(bookId);
		}
		return null;
	}

	public boolean deleteLibData(int bookId) {
		if(db.libData.containsKey(bookId)) {
			db.libData.remove(bookId);
			return true;
		}
		return false;
	}

	public ArrayList<Library> getAllData() {
		return new ArrayList<>(db.libData.values());
	}

	public boolean checkIfExist(int bookId) {
		return db.libData.containsKey(bookId);
	}

	public String getUserBasedOnBookId(int bookId) {
		return db.libData.get(bookId).getUserCollegeId();
	}

	public ArrayList<Library> getLibDataBasedOnUser(String userCollegeId) {
		ArrayList<Library> filteredData = new ArrayList<>();
		for(Library lib: db.libData.values()) {
			if(lib.getUserCollegeId().equalsIgnoreCase(userCollegeId)) {
				filteredData.add(lib);
			}
		}
		return filteredData;
	}
}