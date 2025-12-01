package utility.advance;
import components.*;

public class Trignometry {
	final static double PI = 3.141592653589793;
	
	public static void menu(int choice) {
		double x;
		// Get Decision if SIN, COS, TAN
		int inChoice = 0;
		if(choice < 4) {
			System.out.println("Whether you provide degrees or radians");
			do {
				System.out.println("1: Degrees");
				System.out.println("2: Radians");
				Components.askInput("Enter your choice either 1 or 2");
				inChoice = Components.getInt();
				if(!(choice == 1 || choice == 2)) Components.showAlert("Invalid Input! Try Again :(");
			} while(!(choice == 1 || choice == 2));
		}
		
	
		if(choice == 4 || inChoice == 1) Components.askInput("Enter a value in degrees: ");
		else if (choice == 5 || inChoice == 2) Components.askInput("Enter a value in radians: ");
		x = Components.getDouble();
		
		if(inChoice == 1) {
			x = Math.toRadians(x);
		}
		
		if(choice == 5 && (x > 2*PI || x < -2*PI)) {
			Components.showAlert("Invalid radian value, try again :)");
			return;
		}
		
		switch(choice) {
			case 1 -> Components.showOutput(""+Math.sin(x));
			case 2 -> Components.showOutput(""+Math.cos(x));
			case 3 -> Components.showOutput(""+Math.tan(x));
			case 4 -> Components.showOutput(""+Math.toRadians(x));
			case 5 -> Components.showOutput(""+Math.toDegrees(x));
		}
		Components.pressToContinue();
	}
	
	
	public static void trignometryMenu() {
		int choice;
		String title = "TRIGNOMETRY OPERATIONS";
		String subtitle = "Here you can compute basic area and perimeter for 2D objects";
		String[] options = {
			"Sin",
			"Cos",
			"Tan",
			"Degrees To Radians",
			"Radians To Degrees",
			"Exit to Advance Menu"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-5): ");
			choice = Components.getInt();
			if (choice > 0 && choice < 5) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Advance Menu...");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}