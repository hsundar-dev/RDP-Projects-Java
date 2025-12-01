package utility;
import components.*;

public class Bitwise {
	public static int bitwiseAnd(int a, int b) {
		return a & b;
	}
	
	public static int bitwiseOr(int a, int b) {
		return a | b;
	}
	
	public static int bitwiseXor(int a, int b) {
		return a ^ b;
	}
	
	public static int bitwiseComplement(int a) {
		return ~a;
	}
	
	public static int leftShift(int a, int b) {
		return a << b;
	}
	
	public static int rightShift(int a, int b) {
		return a >> b;
	}
	
	public static int unsignedRightShift(int a, int b) {
		return a >>> b;
	}
	
	public static void menu(int choice) {
		int a = 0, b = 0;
		if(choice == 4) {
			Components.askInput("Enter a number: ");
			a = Components.getInt();
		} else {
			Components.askInput("Enter number 1: ");
			a = Components.getInt();
			Components.askInput("Enter number 2: ");
			b = Components.getInt();
		}
		
		switch(choice) {
			case 1:
				Components.showOutput(a+" & "+b+" is "+bitwiseAnd(a,b));
				break;
			case 2:
				Components.showOutput(a+" | "+b+" is "+bitwiseOr(a,b));
				break;
			case 3:
				Components.showOutput(a+" ^ "+b+" is "+bitwiseXor(a,b));
				break;
			case 4:
				Components.showOutput("~"+a+" is "+bitwiseComplement(a));
				break;
			case 5:
				Components.showOutput(a+" << "+b+" is "+leftShift(a,b));
				break;
			case 6:
				Components.showOutput(a+" >> "+b+" is "+rightShift(a,b));
				break;
			case 7:
				Components.showOutput(a+" >>> "+b+" is "+unsignedRightShift(a,b));
				break;
		}
		Components.pressToContinue();
	}
	
	public static void bitwiseMenu() {
		int choice;
		String title = "BITWISE OPERATIONS";
		String subtitle = "Here you can play with bits";
		String[] options = {
			"AND",
			"OR",
			"XOR",
			"Complement",
			"Left Shift",
			"Right Shift",
			"Unsigned Right Shift",
			"Exit to Main Menu"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-7): ");
			choice = Components.getInt();
			if (choice > 0 && choice < 8) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Main Menu.........");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}

