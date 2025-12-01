package models;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Library {
	private int id;
	private static int idGen = 0;
	private int bookId;
	private String userCollegeId;
	private LocalDateTime issuedDate;
	private LocalDateTime dueDate;
	
	public Library(int bookId, String userCollegeId) {
		this.id = idGen++;
		this.bookId = bookId;
		this.userCollegeId = userCollegeId;
		this.issuedDate = LocalDateTime.now();
		this.dueDate = issuedDate.plusDays(15);
	}

	public int getId() {
		return this.id;
	}
	
	public int getBookId() {
		return this.bookId;
	}
	
	public String getUserCollegeId() {
		return this.userCollegeId;
	}

	public LocalDateTime getIssuedDate() {
		return this.issuedDate;
	}

	public LocalDateTime getDueDate() {
		return this.dueDate;
	}

	public boolean isUnderDueDate() {
		return LocalDateTime.now().isBefore(this.dueDate);
	}

	public String getIssuedDateInString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:a");
		return this.issuedDate.format(formatter);
	}

	public String getDueDateInString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:a");
		return this.dueDate.format(formatter);
	}
}