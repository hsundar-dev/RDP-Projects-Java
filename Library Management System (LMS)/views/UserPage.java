import java.util.*;
import controllers.*;
import models.*;
import utils.*;

public class UserPage {
	UserController userControl;

	public UserPage(UserController userControl) {
		this.userControl = userControl;
	}

	public void showAllUser() {
		ArrayList<User> users = userControl.getAllUser();

		if(users.isEmpty()) {
			Output.showErrorMessage("There are no users");
			return;
		}

		showUserHeader();

		Output.showN("");

		for(User user: users) {
			showOneUser(user);
			Output.showN("");
		}
	}

	public void showUserHeader() {
		Output.showF(
        "%-10s | %-20s | %s\n",
        	"college Id", "Name", "Phone Number"
    	);
	}

	public void showOneUser(User user) {
		String collegeId = user.getCollegeId();
		String name = user.getName();
		String phoneNum = user.getPhoneNum();

		Output.showF(
        "%-10s | %-20s | %s",
        	collegeId, name, phoneNum
    	);
	}

	public void createUser() {
		String name = Input.getString("Enter the name");
		String phoneNum = Input.getString("Enter the phone Number");
		User newUser = new User();
		int choice;
		Output.showN("1 - Student");
		Output.showN("2 - Staff");
		while(true) {
			choice = Input.getInt("Enter your choice between 1 and 2");
			if(choice >= 1 && choice <= 2) {
				break;
			} else {
				Output.showWarningMessage("Invalid Choice! Try Again");
			}
		}
		switch(choice) {
			case 1 -> newUser = new Student();
			case 2 -> newUser = new Staff();
		}
		newUser.setId();
		newUser.setName(name);
		newUser.setPhoneNum(phoneNum);
		userControl.addUser(newUser);
	}

	public void userMainMenu() {
		while(true) {
			Output.showN("\nUser Page Menu");
			int choice = Input.getMenuInput(
				"Add User",
				"Show All User"
			);

			if(choice == 0) return;

			switch(choice) {
				case 1 -> createUser();
				case 2 -> showAllUser();
			}
		}
	}
}