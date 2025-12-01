package controllers;
import java.util.*;
import models.*;
import db.*;

public class UserController {
	UserDBHelper userHelper;

	public UserController() {
		userHelper = new UserDBHelper();
	}

	public void addUser(User user) {
		userHelper.addUser(user);
	}

	public ArrayList<User> getAllUser() {
		return userHelper.getAllData();
	}

	public boolean checkIfExist(String userCollegeId) {
		return userHelper.checkIfExist(userCollegeId);
	}

	public User getUser(String userCollegeId) {
		if(checkIfExist(userCollegeId)) {
			return userHelper.getUser(userCollegeId);
		}
		return null;
	}
}