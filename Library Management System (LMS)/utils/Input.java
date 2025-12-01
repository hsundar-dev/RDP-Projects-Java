package utils;
import java.util.*;

public class Input {
	private static Scanner sc = new Scanner(System.in);
	
	public static int getInt(String text) {
		System.out.print(text+": ");
		int num = sc.nextInt();
		sc.nextLine();
		return num;
	}
	
	public static String getString(String text) {
		System.out.print(text+": ");
		String str = sc.nextLine();
		return str;
	}
	
	public static char getChar(String text) {
		System.out.print(text+": ");
		char ch = sc.nextLine().charAt(0);
		return ch;
	}

	public static <T extends Enum<T>> int getEnumInput(T[] values) {
		int count = 0;
		for(T en: values) {
			System.out.println(count+" - "+en.name());
			count++;
		}
		count--;
		while(true) {
			int choice = getInt("Enter your choice between 0 - "+count);
			if(choice >= 0 && choice <= count) {
				return choice;
			} else {
				Output.showWarningMessage("Incorrect Choice Try Again!");
			}
		}
	}

	public static int getMenuInput(String ... options) {
		int count = 0;
		for(String str: options) {
			count++;
			System.out.println(count+" - "+str);
		}
		System.out.println("0 - Back");
		while(true) {
			int choice = getInt("Enter your choice between 0 - "+count);
			if(choice >= 0 && choice <= count) {
				return choice;
			} else {
				Output.showWarningMessage("Incorrect Choice Try Again!");
			}
		}
	}

	public static boolean askContinueInput() {
		String str = getString("Simply press 'Enter' to continue, press any 'Key' and 'Enter' to cancel");
		return str.isEmpty();
	} 
}