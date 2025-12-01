import views.*;
import utils.*;
import controllers.*;

public class Main {
	public static void main(String[] args) {
		BookController bookControl = new BookController();
		UserController userControl = new UserController();
		CirculateBookController circulationControl = new CirculateBookController();

		BookPage book = new BookPage(bookControl);
		UserPage user = new UserPage(userControl);
		CirculatePage circulation = new CirculatePage(circulationControl, bookControl, userControl);

		Output.showN("Welcome to LMS");
		while(true) {
			Output.showN("\nLMS Main Menu");
			int choice = Input.getMenuInput(
				"Book Menu",
				"Member Menu",
				"Circulation Menu"
			);
			if(choice == 0) return;
			switch(choice) {
				case 1 -> book.bookMainMenu();
				case 2 -> user.userMainMenu();
				case 3 -> circulation.circulateMainPage();
			}
		}
	}
}