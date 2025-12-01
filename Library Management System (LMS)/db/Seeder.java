package db;
import java.util.*;
import models.*;

public class Seeder {
	public ArrayList<BookAuthor> seedAuthor() {
		ArrayList<BookAuthor> authorData = new ArrayList<>();
		authorData.add(new BookAuthor("Schilber Schatz"));
		authorData.add(new BookAuthor("Thiruvalluvar"));
		return authorData;
	} 

	public ArrayList<BookPublisher> seedPublisher() {
		ArrayList<BookPublisher> publisherData = new ArrayList<BookPublisher>();
		publisherData.add(new BookPublisher("Pearson"));
		publisherData.add(new BookPublisher("Tamil Sangam"));
		return publisherData;
	}

	public ArrayList<Book> seedBook() {
		ArrayList<Book> bookData = new ArrayList<>();
		bookData.add(new Book(
			"123-456-125-7895",
			"Database Management System",
			0,
			0,
			BookGenere.SCIFI,
			1500
		));

		bookData.add(new Book(
			"123-456-125-7895",
			"Database Management System",
			0,
			0,
			BookGenere.SCIFI,
			1500
		));

		bookData.add(new Book(
			"123-456-125-7895",
			"Database Management System",
			0,
			0,
			BookGenere.SCIFI,
			1500
		));

		bookData.add(new Book(
			"123-456-563-7856",
			"Thirukural",
			1,
			1,
			BookGenere.PHILOSOPHY,
			500
		));

		bookData.add(new Book(
			"123-456-563-7856",
			"Thirukural",
			1,
			1,
			BookGenere.PHILOSOPHY,
			500
		));

		bookData.add(new Book(
			"123-456-563-7856",
			"Thirukural",
			1,
			1,
			BookGenere.PHILOSOPHY,
			500
		));

		return bookData;
	}

	public ArrayList<User> seedUser() {
		ArrayList<User> userData = new ArrayList<>();
		User newUser;
		newUser = new Student();
		newUser.setId();
		newUser.setName("User 1");
		newUser.setPhoneNum("456789136");
		userData.add(newUser);

		newUser = new Student();
		newUser.setId();
		newUser.setName("User 2");
		newUser.setPhoneNum("456789136");
		userData.add(newUser);

		newUser = new Staff();
		newUser.setId();
		newUser.setName("User 3");
		newUser.setPhoneNum("456789136");
		userData.add(newUser);

		newUser = new Student();
		newUser.setId();
		newUser.setName("User 4");
		newUser.setPhoneNum("456789136");
		userData.add(newUser);

		newUser = new Staff();
		newUser.setId();
		newUser.setName("User 5");
		newUser.setPhoneNum("456789136");
		userData.add(newUser);
		return userData;
	}

	public ArrayList<Library> seedLibrary() {
		ArrayList<Library> libData = new ArrayList<>();
		libData.add(new Library(0, "STU0"));
		libData.add(new Library(2, "STU2"));
		libData.add(new Library(3, "STF0"));
		libData.add(new Library(1, "STF1"));
		return libData;
	}
}