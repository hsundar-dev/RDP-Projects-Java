import components.Components;
import utilities.*;
import java.time.LocalDate;

public class UI {
	public static void showBusInfo(Bus bus, LocalDate date) {
		User user = DB.getBusOperator(bus.getBusOperatorUserName());
		System.out.print(user.getName()+" ");
		System.out.print(bus.getBusBrand()+" ");
		System.out.print(bus.getBusType().name()+" ");
		System.out.print((bus.getIsAc() ? Components.GREEN+"A/C" : Components.RED+"Non A/C")+Components.RESET+" ");
		System.out.print("💺 "+DBHandler.getAvailableSeats(bus, date));
		System.out.println();
	}
	
	public static void showBusInfo(Bus bus) {
		User user = DB.getBusOperator(bus.getBusOperatorUserName());
		System.out.print(user.getName()+" ");
		System.out.print(bus.getBusBrand()+" ");
		System.out.print(bus.getBusNoPlate()+" ");
		System.out.print(bus.getBusType().name()+" ");
		System.out.print((bus.getIsAc() ? Components.GREEN+"A/C" : Components.RED+"Non A/C")+Components.RESET+" ");
		System.out.print(bus.getFromPlace().name()+" -> "+bus.getToPlace().name());
		System.out.println();
	}
	
	public static void showBusInfoForBusOp(Bus bus) {
		System.out.print(bus.getBusBrand()+" ");
		System.out.print(bus.getBusNoPlate()+" ");
		System.out.print(bus.getBusType().name()+" ");
		System.out.print((bus.getIsAc() ? Components.GREEN+"A/C" : Components.RED+"Non A/C")+Components.RESET+" ");
		System.out.print(bus.getFromPlace().name()+" -> "+bus.getToPlace().name());
		System.out.println();
	}
	
	public static void showBooking(Booking booking) {
		Bus bus = DB.getBus(booking.getBusId());
		System.out.print(booking.getDateOfBooking().toString()+" ");
		showBusInfo(bus);
	}
	
	public static void showBookingForBusOp(Booking booking) {
		System.out.print((DB.getUser(booking.getUserName())).getName()+" ");
		Bus bus = DB.getBus(booking.getBusId());
		System.out.print(booking.getDateOfBooking().toString()+" ");
		showBusInfoForBusOp(bus);
	}
}