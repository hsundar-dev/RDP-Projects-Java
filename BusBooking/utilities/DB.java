package utilities;
import java.util.*;

public class DB {
    private static HashMap<String, User> userData = new HashMap<>();
    private static HashMap<String, User> busOperatorData = new HashMap<>();
	private static HashMap<Integer, Bus> busData = new HashMap<>();
    private static HashMap<String, ArrayList<Bus>> busOperatorBusMapData = new HashMap<>();
    private static HashMap<Integer, Booking> bookingData = new HashMap<>();
	private static HashMap<Integer, ArrayList<Booking>> busBookingMapData = new HashMap<>();
    
    public static void addUser(User user) {
        userData.put(user.getUserName(), user);
    }
    
    public static User getUser(String userName) {
        return userData.get(userName);
    }
    
    public static void addBusOperator(User user) {
        busOperatorData.put(user.getUserName(), user);
    }
    
    public static User getBusOperator(String userName) {
        return busOperatorData.get(userName);
    }
	
	public static void addBus(Bus bus) {
		busData.put(bus.getId(), bus);
		setBusOperatorBusMapData(bus.getBusOperatorUserName(), bus);
	}
	public static Bus getBus(int id) {
		return busData.get(id);
	}
	public static HashMap<Integer, Bus> getBus() {
		return busData;
	}
    
    private static void setBusOperatorBusMapData(String userName, Bus bus) {
        if(busOperatorBusMapData.containsKey(userName)) {
            busOperatorBusMapData.get(userName).add(bus);
        } else {
            ArrayList<Bus> buses = new ArrayList<>();
            buses.add(bus);
            busOperatorBusMapData.put(userName , buses);
        }
    }
    public static ArrayList<Bus> getBusOperatorBusMapData(String userName) {
        return busOperatorBusMapData.get(userName);
    }

    public static void addBooking(Booking booking) {
        bookingData.put(booking.getId(), booking);
		setBusBookingMapData(booking.getBusId(), booking);
    }
    public static HashMap<Integer, Booking> getBooking() {
        return bookingData;
    }
	
	private static void setBusBookingMapData(int busId, Booking booking) {
        if(busBookingMapData.containsKey(busId)) {
            busBookingMapData.get(busId).add(booking);
        } else {
            ArrayList<Booking> bookings = new ArrayList<>();
            bookings.add(booking);
            busBookingMapData.put(busId, bookings);
        }
    }
	
    public static ArrayList<Booking> getBusBookingMapData(int busId) {
        return busBookingMapData.get(busId);
    }
}
