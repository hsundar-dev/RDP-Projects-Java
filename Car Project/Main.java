import java.util.*;
import car.*;
import utility.*;

public class Main {
	static Scanner sc = new Scanner(System.in);
	
	public static Engine getEngineDetails() {
		// Engine Number
		System.out.print("Enter Engine Number: ");
		String engineNum = sc.nextLine();
		
		// Fuel Type
		System.out.println("Select Fuel Type Specification");
		Engine.Fuel[] fuelValues = Engine.Fuel.values();
		String[] fuelOptions = new String[fuelValues.length];
		for (int i = 0; i < fuelValues.length; i++) {
			fuelOptions[i] = fuelValues[i].name();
		}
		int fuelChoice = Helper.showMenuAndAskInput(fuelOptions);
		Engine.Fuel fuel = Engine.Fuel.values()[fuelChoice - 1];
		
		// Cylinder Alignment
		System.out.println("Select Cylinder Specification");
		Engine.CylinderAlignment[] cylinderValues = Engine.CylinderAlignment.values();
		String[] cylinderOptions = new String[cylinderValues.length];
		for (int i = 0; i < cylinderValues.length; i++) {
			cylinderOptions[i] = cylinderValues[i].name();
		}
		int cylinderChoice = Helper.showMenuAndAskInput(cylinderOptions);
		Engine.CylinderAlignment cylinder = Engine.CylinderAlignment.values()[cylinderChoice - 1];
		
		// StrokeCycle
		System.out.print("Enter Engine Horse Power: ");
		double horsePower = sc.nextDouble();
		
		return new Engine(engineNum, fuel, cylinder, horsePower);
	}
	
	public static Car.GearType getGearDetails() {
		System.out.println("Select Gear Type Specification");
		Car.GearType[] values = Car.GearType.values();
		String[] options = new String[values.length];
		for (int i = 0; i < values.length; i++) {
			options[i] = values[i].name();
		}
		int choice = Helper.showMenuAndAskInput(options);
		return Car.GearType.values()[choice - 1];
	}
	
	public static Car.BodyType getBodyDetails() {
		System.out.println("Select Body Type Specification");
		Car.BodyType[] values = Car.BodyType.values();
		String[] options = new String[values.length];
		for (int i = 0; i < values.length; i++) {
			options[i] = values[i].name();
		}
		int choice = Helper.showMenuAndAskInput(options);
		return Car.BodyType.values()[choice - 1];
	}
	
	public static Car makeCar() {
		System.out.print("Car Brand Name: ");
		String brandName = sc.nextLine();
		
		System.out.print("Car Model Name: ");
		String carModel = sc.nextLine();
		System.out.print("Price of the Car: ");
		double price = sc.nextDouble();
		sc.nextLine(); // For Safety
		System.out.print("Chasis Number of the Car: ");
		String chasisNum = sc.nextLine();
		
		Car car = new Car(brandName, carModel, price, chasisNum); // Car Created

		// Engine Specifications
		System.out.println("Now Engine Specifications");
		Engine engine = getEngineDetails();
		car.insertEngine(engine);
		
		// Gear Specifications
		System.out.println("Now Gear Specifications");
		Car.GearType gearType = getGearDetails();
		car.setGearBox(gearType);
		
		// Body Sepecifications
		System.out.println("Now Body Specifications");
		Car.BodyType bodyType = getBodyDetails();
		car.setBodyType(bodyType);
		
		return car;
	}
	
	public static void registerCar(Car car) {
		System.out.print("Enter the Customer Name: ");
		String cusName = sc.nextLine();
		sc.nextLine(); // Safety
		System.out.print("Enter Customer Mobile Num: ");
		String number = sc.nextLine();
		System.out.print("Enter Licence Number: ");
		String licence = sc.nextLine();
		car.registerCarForUser(cusName, number, licence);
	}

	public static void main(String[] args) {
		/*System.out.println("WELCOME TO CAR ECOSYSTEM");
		System.out.println("Level 1: Build a Car");
		Car car = makeCar();
		System.out.println("Level 2: Register Car To User");
		registerCar(car);*/
		// Now Ready to Race
		Car car = new Car();
		System.out.println("Level 3: Ready on Road");
		car.startTheCar();
		
		car.pressClutch(1);
		car.shiftGear(true);
		car.pressClutch(0);
		while(car.isCarOn()) {
			for(float i=0;i<=1.0;i+=0.1) {
				car.pressAccelerator(i);
				car.showDisplay();
			}
		}
	}
}