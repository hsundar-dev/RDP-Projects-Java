package db;
import models.*;
import java.util.*;

public class UserDBHelper {
	DataBase db;
	
	public UserDBHelper() {
		this.db = new DataBase();
		db.userData = new HashMap<>();
		// Data Seeder
		Seeder seed = new Seeder();
		for(User user: seed.seedUser()) {
			addUser(user);
		}
	}
	
	public boolean addUser(User user) {
		if(db.userData.containsKey(user.getCollegeId())) {
			return false;
		}
		db.userData.put(user.getCollegeId(), user);
		return true;
	}

	public ArrayList<User> getAllData() {
		return new ArrayList<>(db.userData.values());
	}
	
	public User getUser(String userCollegeId) {
		if(db.userData.containsKey(userCollegeId)) {
			return db.userData.get(userCollegeId);
		}
		return null;
	}
	
	public User deleteUser(String userCollegeId) {
		if(db.userData.containsKey(userCollegeId)) {
			return db.userData.remove(userCollegeId);
		}
		return null;
	}
	
	public boolean checkIfExist(String userCollegeId) {
		return db.userData.containsKey(userCollegeId);
	}
}