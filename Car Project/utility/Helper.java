package utility;
import java.util.Scanner;

public class Helper {
	static Scanner sc = new Scanner(System.in);
	
	public static int showMenuAndAskInput(String[] list) {
		int choice = 0;
		do { 
			for(int i=0;i<list.length;i++) {
				System.out.println((i+1)+" - "+list[i]);
			}
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			if(choice <= 0 || choice > list.length) {
				System.out.println("Wrong Input Try Again!");
			} else {
				return choice;
			}
		} while(choice <= 0 || choice > list.length);
		return 0;
	}
}