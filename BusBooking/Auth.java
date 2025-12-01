import java.util.Scanner;
import utilities.*;

public class Auth {
	final static String RESET = "\u001B[0m";
	final static String GREEN = "\u001B[32m";
	final static String BLUE = "\u001B[34m";
	final static String YELLOW = "\u001B[33m";
	final static String RED= "\u001B[31m";
	
	static Scanner sc = new Scanner(System.in);
	
	public static int passwordStrength(String password) {
        int level = 1;
        if(password.length() >= 8) {
            int[] arraySign = getArraySign(password);
            if(arraySign[1] > 0 && arraySign[0] > 0) {
                level++;
                if(arraySign[2] > 0) {
                    level++;
                    if(arraySign[3] > 0) return ++level;
                }
            }
        }
        return level;
    }

    public static int[] getArraySign(String password) {
        int[] arraySign = new int[4];
        char[] array = password.toCharArray();
        for(char ch: array) {
            if(ch >= 'A' && ch <= 'Z') arraySign[1]++;
            else if(ch >= 'a' && ch <= 'z') arraySign[0]++;
            else if(ch >= '0' && ch <= '9') arraySign[2]++;
            else arraySign[3]++;
        }
        return arraySign;
    }
	
	private static User register() {
		User user = new User();
		user.setId();
		System.out.print("Enter your name: ");
		user.setName(sc.nextLine());
		System.out.print("Enter your phoneNum: ");
		user.setPhoneNum(sc.nextLong());
		sc.nextLine();
		System.out.print("Enter your user name: ");
		user.setUserName(sc.nextLine());
		String passwd;
		while(true) {
			System.out.print("Enter your password: ");
			passwd = sc.nextLine();
			int level = passwordStrength(passwd);
			System.out.print("Your Pasword Strength: ");
			switch(level) {
				case 1 -> System.out.print(RED+"Weak"+RESET);
				case 2 -> System.out.print(YELLOW+"Medium"+RESET);
				case 3 -> System.out.print(BLUE+"Good"+RESET);
				case 4 -> System.out.print(GREEN+"Strong"+RESET);
			}
			System.out.println();
			if(level == 3 || level == 4) {
				break;
			} else {
				System.out.println("Enhance your password by adding a Upper Case, Number and a Special Char, Try Again!");
			}
		}
		user.setPassword(passwd);
		return user;
	}
	
	public static User registerUser() {
		User user = register();
		DB.addUser(user); // DB save
		return user;
	}
	
	public static User registerBusOperator() {
		User user = register();
		DB.addBusOperator(user);
		return user;
	}
	
	public static User loginUser() {
		boolean isAuth = false;
		User user;
		do {
			System.out.print("Enter your user name: ");
			String userName = sc.nextLine();
			System.out.print("Enter your password: ");
			String password = sc.nextLine();
			user = DB.getUser(userName);
			if(user == null) {
				System.out.println("User Name not found please enter correctly");
			} else {
				if(password.equals(user.getPassword())) {
					isAuth = true;
				} else {
					System.out.println("Password Wrong");
				}
			}
		} while(!isAuth);
		return user;
	}
	
	public static User loginBusOperator() {
		boolean isAuth = false;
		User user;
		do {
			System.out.print("Enter your user name: ");
			String userName = sc.nextLine();
			System.out.print("Enter your password: ");
			String password = sc.nextLine();
			user = DB.getBusOperator(userName);
			if(user == null) {
				System.out.print("User Name not found please enter correctly");
			} else {
				if(password.equals(user.getPassword())) {
					isAuth = true;
				} else {
					System.out.print("Password Wrong");
				}
			} 
		} while(!isAuth);
		return user;
	}
}