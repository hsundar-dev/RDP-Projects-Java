package utility.advance;
import components.*;

/* Needs to extend the volume and make it 3D*/

class Area {
	final static double PI = 3.141592653589793;
	
	public static void square() {
		System.out.println("Area of Square");
		Components.askInput("Enter the length of square: ");
		double a = Components.getDouble();
		Components.showOutput("Area: "+a*a);
	}
	
	public static void rectangle() {
		System.out.println("Area of Rectange");
		Components.askInput("Enter the length of rectangle: ");
		double l = Components.getDouble();
		Components.askInput("Enter the breadth of rectangle: ");
		double b = Components.getDouble();
		Components.showOutput("Area: "+l*b);
	}
	
	public static void circle() {
		System.out.println("Area of Circle");
		Components.askInput("Enter the radius of circle: ");
		double r = Components.getDouble();
		Components.showOutput("Area: "+PI*r*r);
	}
	
	public static void triangle() {
		System.out.println("Area of Triangle");
		Components.askInput("Enter the base of triangle: ");
		double b = Components.getDouble();
		Components.askInput("Enter the height of triangle: ");
		double l = Components.getDouble();
		Components.showOutput("Area: "+0.5*b*l);
	}
}

class Perimeter {
	final static double PI = 3.141592653589793;
	
	public static void square() {
		System.out.println("Perimeter of Square");
		Components.askInput("Enter the length of square: ");
		double a = Components.getDouble();
		Components.showOutput("Perimeter: "+4*a);
	}
	
	public static void rectangle() {
		System.out.println("Perimeter of Rectange");
		Components.askInput("Enter the length of rectangle: ");
		double l = Components.getDouble();
		Components.askInput("Enter the breadth of rectangle: ");
		double b = Components.getDouble();
		Components.showOutput("Perimeter: "+2*(l+b));
	}
	
	public static void circle() {
		System.out.println("Circumference of Circle");
		Components.askInput("Enter the radius of circle: ");
		double r = Components.getDouble();
		Components.showOutput("Circumference: "+2*PI*r);
	}
	
	public static void triangle() {
		System.out.println("Perimeter of Triangle");
		Components.askInput("Enter the length 1 of triangle: ");
		double l1 = Components.getDouble();
		Components.askInput("Enter the length 2 of triangle: ");
		double l2 = Components.getDouble();
		Components.askInput("Enter the length 3 of triangle: ");
		double l3 = Components.getDouble();
		Components.showOutput("Perimeter: "+l1+l2+l3);
	}
}

public class Mensuration {	
	public static void menu(int choice) {
		int inChoice;
		boolean isArea;
		
		while(true) {
			System.out.println("Do you want to compute area or perimeter: ");
			System.out.println("1: Area");
			System.out.println("2: Perimeter");
			Components.askInput("Enter your option either 1 or 2: ");
			inChoice = Components.getInt();
			if (inChoice == 1 || inChoice == 2) {isArea = inChoice == 1; break;}
			else Components.showAlert("Invalid Input! Try Again :(");
		}
		
		switch(choice) {
			case 1:
				if(isArea) Area.square();
				else Perimeter.square();
				break;
				
			case 2:
				if(isArea) Area.rectangle();
				else Perimeter.rectangle();
				break;
			case 3:
				if(isArea) Area.circle();
				else Perimeter.circle();
				break;
			case 4:
				if(isArea) Area.triangle();
				else Perimeter.triangle();
				break;
		}
		Components.pressToContinue();
	}
	
	
	public static void mensurationMenu() {
		int choice;
		String title = "RELATION OPERATIONS";
		String subtitle = "Here you can compute basic area and perimeter for 2D objects";
		String[] options = {
			"Square",
			"Rectangle",
			"Circle",
			"Triangle",
			"Exit to Main Menu"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0-4): ");
			choice = Components.getInt();
			if (choice > 0 && choice < 4) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Main Menu.........");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}