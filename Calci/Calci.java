/**
* <h1> Calci - An Advance Calculator <h1>
* <h5> It calculates like a ordinary calculator but contains everything needed <h5>
* It has several operations and an advance auto calculate function which allows user
* to directly enter the expression which automatically identifies and calculates accordingly
* @author Hemasundar
* @version 1.0
* @since 2025-08-04
*/
import utility.*;
import components.*;

public class Calci {
	public static void menu(int choice) {
		switch(choice) {
			case 1 -> Auto.autoMenu();
			case 2 -> Arithmetic.arithmeticMenu();
			case 3 -> Bitwise.bitwiseMenu();
			case 4 -> Relation.relationMenu();
			case 5 -> Unary.unaryMenu();
			case 6 -> Advance.advanceMenu();
		}
	}
	
	public static boolean checkExit() {
		Components.printExitBox();
		char choice;
		boolean checkBounds;
		do {
			Components.askInput("Enter either y or n: ");
			choice = Components.getChar();
			checkBounds = (choice == 'y' || choice == 'n');
			if(!checkBounds) Components.showAlert("Invalid Input! Try Again :(");
		} while(!checkBounds);
		
		return choice == 'y'; 
	}
	
	public static void main(String[] args) {
		// Main Menu
		Components.patternInfo();
		System.out.println("  - Packed With DX (Developer Experience)");
		System.out.println("  Welcome to Calci, Calculates Literally Everything!\n");
		int choice;
		String title = "MAIN MENU";
		String subtitle = "";
		String[] options = {
			"Auto Operations",
			"Arithmetic Operations",
			"Bitwise Operations",
			"Relational Operations",
			"Unary Operations",
			"Advance Operations",
			"Exit to Windows"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-6): ");
			choice = Components.getInt();
			if(choice == 0){
				if(checkExit()) Components.showEndCredits();
				else choice = 1;
			} else if (choice > 0 && choice < 7) menu(choice);
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}