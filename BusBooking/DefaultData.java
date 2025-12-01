import utilities.*;
import java.time.LocalDate;

public class DefaultData {
	public static User getDefaultUserData() {
		User user = new User();
		user.setName("No Name");
		user.setPhoneNum(987654321);
		user.setUserName("username");
		user.setPassword("Pass@Word123");
		return user;
	}
	
	public static User getDefaultBusOperatorData() {
		User user = new User();
		user.setId();
		user.setName("No Name OP");
		user.setPhoneNum(987689321);
		user.setUserName("opusername");
		user.setPassword("Pass@Word123");
		DB.addBus(DefaultData.getDefaultBusData(user));
		return user;
	}
	
	public static Bus getDefaultBusData(User user) {
		Bus bus = new Bus();
		bus.setId();
		bus.setBusOperatorUserName(user.getUserName());
		bus.setBusBrand("Volvo");
		bus.setBusNoPlate("TN-56 2895");
		bus.setBusType(BusType.values()[2]);
		bus.setNoSeats(60);
		bus.setIsAc(true);
		bus.setFromPlace(Place.values()[2]);
		bus.setToPlace(Place.values()[3]);
		return bus;
	}

	public static Booking getDefaultBookingData() {
		Booking booking = new Booking("opusername", 0, LocalDate.now());
		return booking;
	}
}