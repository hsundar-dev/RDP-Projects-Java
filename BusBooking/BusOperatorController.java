import utilities.*;
import java.util.*;

public class BusOperatorController {
    static Scanner sc = new Scanner(System.in);

    static <T extends Enum<T>> T getSelectionOfEnum(T[] values) {
		int id = 0;
		for(Enum ens: values) {
			System.out.println(id+" - "+ens.name());
			id++;
		}
		while(true) {
			System.out.print("Enter your choice between(0 - "+(id-1)+"): ");
			int ch = sc.nextInt();
			if(ch >= 0 && ch < id) {
				return values[ch];
			} else {
				System.out.println("Incorrect choice! Enter correct choice please!");
			}
		}
	}

    static boolean askYesOrNo() {
        while(true) {
            System.out.print("Enter 'y' for yes or 'n' for No: ");
            char choice = sc.nextLine().toLowerCase().charAt(0);
            if(choice != 'y' && choice != 'n') {
                System.out.println("Please Enter Correct Choice");
            } else {
                return choice == 'y' ? true : false;
            }
        }
    } 

    public static void addBus(User user) {
        Bus bus = new Bus();
        bus.setId();
        bus.setBusOperatorUserName(user.getUserName());
        System.out.print("Enter the bus brandName: ");
        bus.setBusBrand(sc.nextLine());
        System.out.print("Enter the bus no Plate: ");
        bus.setBusNoPlate(sc.nextLine());
        System.out.println("Enter the bus type: ");
        bus.setBusType(getSelectionOfEnum(BusType.values()));
        System.out.print("Enter the no of seats: ");
        bus.setNoSeats(sc.nextInt());
        sc.nextLine();
        System.out.println("Is AC");
        bus.setIsAc(askYesOrNo());
        System.out.println("Select the from place: ");
        bus.setFromPlace(getSelectionOfEnum(Place.values()));
        while(true) {
            System.out.println("Select the to place: ");
            bus.setToPlace(getSelectionOfEnum(Place.values()));
            if(bus.getFromPlace().equals(bus.getToPlace())) {
                System.out.println("To Place must not be equal to from place");
            } else {
                break;
            }
        }
        sc.nextLine();
        DB.addBus(bus);
    }
	
	public static void showMyBuses(User user) {
		ArrayList<Bus> buses = DB.getBusOperatorBusMapData(user.getUserName());
		if(buses == null || buses.size() < 1) {
			System.out.println("There are no buses add some");
			return;
		}
		for(Bus bus: buses) {
			UI.showBusInfoForBusOp(bus);
		}
	}
	
	public static void showBookings(User user) {
		ArrayList<Bus> buses = DB.getBusOperatorBusMapData(user.getUserName());
		if(buses == null) {
			System.out.println("Sorry there are no buses added yet please add some");
			return;
		}
		boolean flag = false;
		for(Bus bus: buses) {
			ArrayList<Booking> bookings = DB.getBusBookingMapData(bus.getId());
			if(bookings == null) {
				continue;
			}
			flag = true;
			for(Booking booking: bookings) {
				UI.showBookingForBusOp(booking);
			}
		}
		if(!flag) {
			System.out.println("Sorry There is no booking yet");
		}
	}
}