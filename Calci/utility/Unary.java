package utility;
import components.*;

public class Unary {
    public static double increment(double a) {
        return ++a;
    }

    public static double decrement(double a) {
        return --a;
    }

    public static int invertSigns(int a) {
        return ~a + 1;
    }
	
	public static void menu(int choice) {
		double a = 0;
		int b = 0;
		
		if(choice == 3) {
			Components.askInput("Enter number a integer number: ");
			b = Components.getInt();
		} else {
			Components.askInput("Enter number a decimal number: ");
			a = Components.getDouble();
		}
		
		switch(choice) {
			case 1:
				Components.showOutput("++"+a+" is "+increment(a));
				break;
			case 2:
				Components.showOutput("--"+a+" is "+decrement(a));
				break;
			case 3:
				Components.showOutput("Absolute of "+a+" is "+invertSigns(b));
				break;
		}
		Components.pressToContinue();
	}
	
	public static void unaryMenu() {
		int choice;
		String title = "UNARY OPERATIONS";
		String subtitle = "Here you can play with Unary Operations";
		String[] options = {
			"Increment",
			"Decrement",
			"Absolute",
			"Exit to Main Menu"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-3): ");
			choice = Components.getInt();
			if (choice > 0 && choice < 4) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Main Menu.........");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}