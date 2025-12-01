package utility;
import components.*;

public class Relation {
	public static boolean isEquals(double a, double b) {
		return a == b;
	}
	
	public static boolean isNotEquals(double a, double b) {
		return a != b;
	}
	
	public static boolean isLessThan(double a, double b) {
		return a < b;
	}
	
	public static boolean isGreaterThan(double a, double b) {
		return a > b;
	}
	
	public static boolean isLessThanOrEquals(double a, double b) {
		return a <= b;
	}
	
	public static boolean isGreaterThanOrEquals(double a, double b) {
		return a >= b;
	}
	
	public static void menu(int choice) {
		double a = 0, b = 0;
		Components.askInput("Enter number 1: ");
		a = Components.getDouble();
		Components.askInput("Enter number 2: ");
		b = Components.getDouble();
		
		switch(choice) {
			case 1:
				Components.showOutput(a+" == "+b+" is "+isEquals(a,b));
				break;
			case 2:
				Components.showOutput(a+" != "+b+" is "+isNotEquals(a,b));
				break;
			case 3:
				Components.showOutput(a+" < "+b+" is "+isLessThan(a,b));
				break;
			case 4:
				Components.showOutput(a+" > "+b+" is "+isGreaterThan(a,b));
				break;
			case 5:
				Components.showOutput(a+" <= "+b+" is "+isLessThanOrEquals(a,b));
				break;
			case 6:
				Components.showOutput(a+" >= "+b+" is "+isGreaterThanOrEquals(a,b));
				break;
		}
		Components.pressToContinue();
	}
	
	public static void relationMenu() {
		int choice;
		String title = "RELATION OPERATIONS";
		String subtitle = "Here you can compare two numbers";
		String[] options = {
			"Equals",
			"Not Equals",
			"Less Than",
			"Greater Than",
			"Less Than or Equals",
			"Greater Tahn Or Equals",
			"Exit to Main Menu"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-6): ");
			choice = Components.getInt();
			if (choice > 0 && choice < 7) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Main Menu.........");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}

