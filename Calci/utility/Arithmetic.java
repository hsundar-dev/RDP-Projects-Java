package utility;
import components.*;

public class Arithmetic {
    public static double addition(double a, double b) {
        return a + b;
    }

    public static double subtraction(double a, double b) {
        return a - b;
    }

    public static double multiplication(double a, double b) {
        return a * b;
    }

    public static double division(double a, double b) {
        return a / b;
    }

    public static double remainder(double a, double b) {
        return a % b;
    }
	
	public static double power(double a, double b) {
		double c;
		for(c=1;b>1;b--) c *= a;
		return c;
	}
	
	public static void menu(int choice) {
		Components.askInput("Enter number 1: ");
		double a = Components.getDouble();
		Components.askInput("Enter number 2: ");
		double b = Components.getDouble();
		
		switch(choice) {
			case 1:
				Components.showOutput(a+" + "+b+" is "+addition(a,b));
				break;
			case 2:
				Components.showOutput(a+" - "+b+" is "+subtraction(a,b));
				break;
			case 3:
				Components.showOutput(a+" x "+b+" is "+multiplication(a,b));
				break;
			case 4:
				if(b == 0) Components.showAlert("Division by zero is not allowed, Please enter a non-zero integer");
				else Components.showOutput(a+" / "+b+" is "+division(a,b));
				break;
			case 5:
				if(b == 0) Components.showAlert("Remainder by divding zero is not allowed, Please enter a non-zero integer");
				else Components.showOutput("The Remainder of "+a+" / "+b+" is "+remainder(a,b)); 
				break;
			case 6:
				Components.showOutput(a+" to power of "+b+" is "+power(a,b));
				break;
		}
		Components.pressToContinue();
	}
	
	public static void arithmeticMenu() {
		int choice;
		String title = "ARITHMETIC OPERATIONS";
		String subtitle = "Here you can play with two numbers";
		String[] options = {
			"Addtion",
			"Subtraction",
			"Multiplication",
			"Division",
			"Remainder",
			"Power",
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