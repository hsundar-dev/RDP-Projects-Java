package utility;
import utility.advance.*;
import components.*;

public class Advance {	
	public static void menu(int choice) {
		switch(choice) {
			case 1:
				Mensuration.mensurationMenu();
				break;
			case 2:
				Trignometry.trignometryMenu();
				break;
		}
	}
	
	public static void advanceMenu() {
		int choice;
		String title = "ADVANCE MENU";
		String subtitle = "";
		String[] options = {
			"Mensuration",
			"Trignometry",
			"Finance",
			"Aptitude",
			"Scientific Constants",
			"Exit to Main Menu"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-5): ");
			choice = Components.getInt();
			if (choice > 0 && choice < 6) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Main Menu.........");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}