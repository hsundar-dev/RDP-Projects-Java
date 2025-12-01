package utilities;
import java.time.LocalDate;

public class Booking {
	private int id;
	private static int count = 0;
	private String userName;
	private int busId;
	private LocalDate dateOfBooking;
	
	public Booking(String userName, int busId, LocalDate date) {
		this.id = count++;
		this.userName = userName;
		this.busId = busId;
		this.dateOfBooking = date;
	}

	public int getId() {
		return this.id;
	}

	public String getUserName() {
		return this.userName;
	}
	
	public int getBusId() {
		return this.busId;
	}

	public void setDateOfBooking(LocalDate localDate) {
		this.dateOfBooking = localDate;
	}
	
	public LocalDate getDateOfBooking() {
		return this.dateOfBooking;
	}
}