package components;
import java.util.Scanner;

public class Components {
	static Scanner sc = new Scanner(System.in);
	final static int NUM_OF_LINES = 50;
	
	final static String BOLD = "\033[0;1m";
	public final static String RESET = "\u001B[0m";
	public final static String GREEN = "\u001B[32m";
	public final static String BLUE = "\u001B[34m";
	public final static String CYAN = "\u001B[36m";
	public final static String RED= "\u001B[31m";
	public final static String YELLOW = "\u001B[33m";
	public final static String MAGNETA = "\u001B[35m";
	
	static String[] colors = {GREEN, BLUE, CYAN, RED, YELLOW, MAGNETA};
	
	public static void printLinesWithN(int n) {
		for(int i=0;i<n;i++) System.out.print("─");
	}
	
	public static void printLines() {
		for(int i=0;i<NUM_OF_LINES;i++) System.out.print("─");
	}
	
	public static void printMenu(String title, String subtitle, String[] content) {
		System.out.print("╭");
		printLines();
		System.out.println("╮");
		alignedPrint(title, 2);
		alignedPrint("", 2);
		int index = 1;
		for(String str: content) {
			if(content.length == index) index = 0;
			alignedPrint(index+" - "+str, 5);
			index++;
		}
		System.out.print("╰");
		printLines();
		System.out.println("╯");
	}

	public static void alignedPrint(String str, int space) {
		int index = 1;
		int lenStr = str.length();
		int getPos;
		if(space == 0) getPos = (NUM_OF_LINES  / 2) - (lenStr / 2);
		else getPos = space;
		System.out.print("│");
		while(index < NUM_OF_LINES+2) {
			if(index == getPos) {
				System.out.print(BOLD+str+RESET);
				index += lenStr;
			}
			else {
				System.out.print(" ");
			}
			index++;
		}
		System.out.println("│");
	}
	
	public static void printExitBox() {
		System.out.print("╭");
		printLines();
		System.out.println("╮");
		alignedPrint("Do You Really Want to Exit", 0);
		alignedPrint("Yes(y) Or No(n)", 0);
		System.out.print("╰");
		printLines();
		System.out.println("╯");
	}
	
	public static void showEndCredits() {
		System.out.print("╭");
		printLines();
		System.out.println("╮");
		alignedPrint("Thanks For Using Bus Booking Keep Travelling :)", 0);
		alignedPrint("Made By Developer 🩵 Made For Travellers", 0);
		alignedPrint("Copyright@2025 All Rights Reserved", 0);
		System.out.print("╰");
		printLines();
		System.out.println("╯");
	}
	
	public static void pressToContinue() {
		System.out.print("Press Enter to Continue.......");
		sc.nextLine();
		sc.nextLine();
	}
	
	public static void showOutput(String str) {
		String alert = "✅ "+str;
		System.out.print("╭");
		printLinesWithN(alert.length()+3);
		System.out.println("╮");
		System.out.println("│ "+GREEN+alert+RESET+" │");
		System.out.print("╰");
		printLinesWithN(alert.length()+3);
		System.out.println("╯");
	}
	
	public static void askInput(String str) {
		System.out.print(CYAN+str+RESET);
	}
	
	public static void showAlert(String str) {
		String alert = "⚠️ "+"Alert! "+str;
		System.out.print("╭");
		printLinesWithN(alert.length()+2);
		System.out.println("╮");
		System.out.println("│ "+YELLOW+alert+RESET+" │");
		System.out.print("╰");
		printLinesWithN(alert.length()+2);
		System.out.println("╯");
	}
	
	public static int getInt() {
		return sc.nextInt();
	}
	
	public static double getDouble() {
		return sc.nextDouble();
	}
	
	public static char getChar() {
		return sc.next().charAt(0);
	}
	
	public static String getString() {
		return sc.nextLine();
	}
}