import utilities.*;
import java.util.*;
import java.time.LocalDate;

public class UserController {
	static Scanner sc = new Scanner(System.in);
	
	static <T extends Enum<T>> T getSelectionOfEnum(T[] values) {
		int id = 0;
		for(Enum ens: values) {
			System.out.println(id+" - "+ens.name());
			id++;
		}
		while(true) {
			System.out.print("Enter your choice between(0 -"+(id-1)+"): ");
			int ch = sc.nextInt();
			if(ch >= 0 && ch < id) {
				return values[ch];
			} else {
				System.out.println("Incorrect choice! Enter correct choice please!");
			}
		}
	}
	
	public static void bookNow(User user) {
		System.out.println("Booking Page");
		Place fromPlace;
		Place toPlace;
		while(true) {
			System.out.println("Where do you start your journey: ");
			fromPlace = getSelectionOfEnum(Place.values());
			System.out.println("Where do you want to go: ");
			toPlace = getSelectionOfEnum(Place.values());
			if(fromPlace.equals(toPlace)) {
				System.out.println("Sorry starting place will not be equal to destination");
			} else {
				break;
			}
		}
		sc.nextLine();
		LocalDate date;
		while(true) {
			System.out.print("Enter your date in the format YYYY-mm-dd: ");
			try {
				date = LocalDate.parse(sc.nextLine());
				if(date == null) {
					System.out.println("The Date must be in the format YYYY-mm-dd");
				} else if(LocalDate.now().isAfter(date)) {
					System.out.println("The Date should be after today");
				} else {
					break;
				}
			} catch(Exception e) {
				System.out.println("The Date must be in the format YYYY-mm-dd");
			}
		}
		ArrayList<Bus> busList = DBHandler.getBusBasedOnFromToPlace(fromPlace, toPlace, date);
		if(busList.size() < 1) {
			System.out.println("Sorry! There are no buses available for the specifications try agin!");
			return;
		}
		System.out.println("Here are some of the Buses Available");
		int index = 0;
		for(Bus bus: busList) {
			System.out.print((index++)+" ");
			UI.showBusInfo(bus, date);
		}
		int id;
		while(true) {
			System.out.print("Enter the number of the bus to book: ");
			id = sc.nextInt();
			if(id >= index) {
				System.out.println("Wrong Input Try Again!");
			} else {
				break;
			}
		}
		Bus bus = busList.get(id);
		Booking booking = new Booking(user.getUserName(), bus.getId(), date);
		DB.addBooking(booking);
	}
	
	public static void showBookings(User user) {
		HashMap<Integer, Booking> bookings = DB.getBooking();
		for(Booking booking: bookings.values()) {
			if(booking.getUserName().equals(user.getUserName())) {
				UI.showBooking(booking);
			}
		}
	}
}