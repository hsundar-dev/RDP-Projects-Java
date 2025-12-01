import java.util.Scanner;
import utilities.*;

public class Main {
	static Scanner sc = new Scanner(System.in);
	
	public static void userAuthPage() {
		int choice;
		boolean isAuthenticated = false;
		String userName = "";
		do {
			System.out.println("User Page");
			System.out.println("1 - Register");
			System.out.println("2 - Login");
			System.out.println("0 - Back");
			System.out.print("Enter your choice between (0 - 2): ");
			choice = sc.nextInt();
			if(choice > 0 && choice <= 2) {
				switch(choice) {
					case 1 -> {
						User user = Auth.registerUser();
						isAuthenticated = true;
						userName = user.getUserName();
					}
						
					case 2 -> {
						User user = Auth.loginUser();
						isAuthenticated = true;
						userName = user.getUserName();
					}
				}
				break;
			} else if(choice != 0) {
				System.out.println("Wrong Input Try Again");
			}
		} while(choice != 0);
		if(isAuthenticated) {
			userHomePage(DB.getUser(userName));
		}
	}
	
	public static void busOperatorAuthPage() {
		int choice;
		boolean isAuthenticated = false;
		String userName = "";
		do {
			System.out.println("Bus Operator Page");
			System.out.println("1 - Register");
			System.out.println("2 - Login");
			System.out.println("0 - Back");
			System.out.print("Enter your choice between (0 - 2): ");
			choice = sc.nextInt();
			if(choice > 0 && choice <= 2) {
				switch(choice) {
					case 1 -> {
						User user = Auth.registerBusOperator();
						isAuthenticated = true;
						userName = user.getUserName();
					}
						
					case 2 -> {
						User user = Auth.loginBusOperator();
						isAuthenticated = true;
						userName = user.getUserName();
					}
				}
				break;
			} else if(choice != 0) {
				System.out.println("Wrong Input Try Again");
			}
		} while(choice != 0);
		if(isAuthenticated) {
			busOperatorPage(DB.getBusOperator(userName));
		}
	}
	
	public static void userHomePage(User user) {
		System.out.println("Welcome! "+user.getName());
		while(true) {
			System.out.println("User Home Page");
			System.out.println("1 - Book Now");
			System.out.println("2 - My Bookings");
			System.out.println("0 - Back");
			System.out.print("Enter your choice between (0 - 2): ");
			int choice = sc.nextInt();
			if(choice > 0 && choice <= 2) {
				switch(choice) {
					case 1 -> UserController.bookNow(user);
					case 2 -> UserController.showBookings(user);
				}
			} else if(choice == 0) {
				return;
			} else {
				System.out.println("Wrong Input Entered Try Again!");
			}
		}
	}
	
	public static void busOperatorPage(User user) {
		System.out.println("Welcome! "+user.getName());
		while(true) {
			System.out.println("Bus Operator Home Page");
			System.out.println("1 - My Buses");
			System.out.println("2 - Add Buses");
			System.out.println("3 - Bookings");
			System.out.println("0 - Back");
			System.out.print("Enter your choice between (0 - 3): ");
			int choice = sc.nextInt();
			if(choice > 0 && choice <= 3) {
				switch(choice) {
					case 1 -> BusOperatorController.showMyBuses(user);
					case 2 -> BusOperatorController.addBus(user);
					case 3 -> BusOperatorController.showBookings(user);
				}
			} else if(choice == 0) {
				return;
			} else {
				System.out.println("Wrong Input Entered Try Again!");
			}
		}
	}
	
	
	
	public static void main(String[] args) {
		/* Default Data
		DB.addUser(DefaultData.getDefaultUserData());
		DB.addBusOperator(DefaultData.getDefaultBusOperatorData());
		DB.addBooking(DefaultData.getDefaultBookingData()); */
		System.out.println("Welcome to Bus Booking Application");
		int choice;
		do {
			System.out.println("Main Menu");
			System.out.println("1 - Bus Operator Page");
			System.out.println("2 - User Page");
			System.out.println("0 - Exit System");
			System.out.print("Enter your choice between (0 - 2): ");
			choice = sc.nextInt();
			if(choice > 0 && choice <= 2) {
				switch(choice) {
					case 1 -> busOperatorAuthPage();
					case 2 -> userAuthPage();
				}
			} else if(choice != 0) {
				System.out.println("Wrong Input Try Again");
			}
		} while(choice != 0);
		System.out.println("Thanks For using the bus booking system");
	}
}