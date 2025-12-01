package components;
import java.util.Scanner;

public class Components {
	static Scanner sc = new Scanner(System.in);
	final static int NUM_OF_LINES = 50;
	
	final static String BOLD = "\033[0;1m";
	final static String RESET = "\u001B[0m";
	final static String GREEN = "\u001B[32m";
	final static String BLUE = "\u001B[34m";
	final static String CYAN = "\u001B[36m";
	final static String RED= "\u001B[31m";
	final static String YELLOW = "\u001B[33m";
	final static String MAGNETA = "\u001B[35m";
	
	static String[] colors = {GREEN, BLUE, CYAN, RED, YELLOW, MAGNETA};
	
	public static void patternInfo() {
		int[][] patternMap = {
			{2,3},{2,4},{2,5},{2,9},{2,13},{2,19},{2,20},{2,21},{2,23},{2,24},{2,25},{2,26},{2,27},
			{3,2},{3,8},{3,10},{3,13},{3,18},{3,25},
			{4,2},{4,7},{4,11},{4,13},{4,18},{4,25},
			{5,2},{5,7},{5,8},{5,9},{5,10},{5,11},{5,13},{5,18},{5,25},
			{6,2},{6,7},{6,11},{6,13},{6,18},{6,25},
			{7,3},{7,4},{7,5},{7,7},{7,11},{7,13},{7,14},{7,15},{7,16},{7,19},{7,20},{7,21},{7,23},{7,24},{7,25},{7,26},{7,27}
		};
		
		int index = 0;
		for (int i = 0; i < 9; i++) {
			for (int j = 1; j < 40; j++) {
				if (index < patternMap.length && i == patternMap[index][0] && j == patternMap[index][1]) {
					String color = colors[i-2];
					System.out.print(BOLD+color+"▀ "+RESET);
					index++;
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	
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
		alignedPrint("Thanks For Using Calci Keep Calculating :)", 0);
		alignedPrint("Made By Developer 🩵 Made For Developer", 0);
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