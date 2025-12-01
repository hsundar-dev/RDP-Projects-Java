package utilities;
import java.util.*;
import java.time.LocalDate;

public class DBHandler {
	public static ArrayList<Bus> getBusBasedOnFromToPlace(Place fromPlace, Place toPlace, LocalDate date) {
		ArrayList<Bus> filteredBus = new ArrayList<Bus>();
		HashMap<Integer, Bus> allBusInfo = DB.getBus();
		for(Bus bus: allBusInfo.values()) {
			if(fromPlace.equals(bus.getFromPlace()) && toPlace.equals(bus.getToPlace())) {
				if(getAvailableSeats(bus, date) > 0) {
					filteredBus.add(bus);
				}
			}
		}
		return filteredBus;
	}
	
	public static int getAvailableSeats(Bus bus, LocalDate date) {
		int count = 0;
		HashMap<Integer, Booking> allBookingData = DB.getBooking();
		for(Booking booking: allBookingData.values()) {
			if(booking.getBusId() == bus.getId() && booking.getDateOfBooking().isEqual(date)) {
				count++;
			}
		}
		return bus.getNoSeats() - count;
	}
}