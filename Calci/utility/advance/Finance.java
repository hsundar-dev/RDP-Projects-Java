package utility.advance;
import java.util.Scanner;

public class Finance {
	static Scanner sc = new Scanner(System.in);
	
	public static void printLines() {
		final int NUM_OF_LINES = 50;
		for(int i=0;i<NUM_OF_LINES;i++) System.out.print("-");
		System.out.println("");
	}
	
	public static void menu(int choice) {
		double x;
		if(choice == 4) System.out.print("Enter a value in degrees: ");
		else System.out.print("Enter a value in radians: ");
		x = sc.nextDouble();
		
		if(choice != 4 && (x > 2*PI || x < -2*PI)) {
			System.out.print("Invalid radian value, try again :)");
			return;
		}
		
		if(choice == 1) System.out.println(Math.sin(x));
		else if(choice == 2) System.out.println(Math.cos(x));
		else if(choice == 3) System.out.println(Math.tan(x));
		else if(choice == 4) System.out.println(Math.toRadians(x));
		else if(choice == 5) System.out.println(Math.toDegrees(x));
	}
	
	public static void financeMenu() s
		int choice;
		printLines();
		System.out.println("Welcome to Finance");
		System.out.println("Here you can compute the financial calculations");
		while(true) {
			System.out.println("FINANCE MENU");
			System.out.println("1: Profit & Loss Prediction");
			System.out.println("2: Simple Interest");
			System.out.println("3: Compound Interest");
			System.out.println("4: Exit to Advance Menu");
			printLines();
			System.out.println("Enter your option between (1-4):");
			choice = sc.nextInt();
			if(choice == 4) return;
			else if (choice > 0 && choice < 4) menu(choice);
			else System.out.println("Invalid Input! Try Again :(");
			printLines();
		}
	}
}