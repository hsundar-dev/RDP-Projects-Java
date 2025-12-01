package car;
import car.*;

public class Car {
	public class Customer {
		String userName;
		String phone;
		String licencePlate;

		public Customer(String userName, String phone, String licencePlate) {
			this.userName = userName;
			this.phone = phone;
			this.licencePlate = licencePlate;
		}
	}

	public enum BodyType {
		SEDAN,
		HATCHBACK,
		SUV,
		SPORTS,
		COUPE;
	}

	public enum GearType {
		STANDARD_H(false),
		SEQUENTIAL(false),
		AMT(true),
		TCA(true),
		CVT(true),
		DCT(true),
		TIPTRONIC(true);

		private boolean isAT;
		private GearType(boolean isAT) {
			this.isAT = isAT;
		}

		boolean isAT() {
			return isAT;
		}
	}
	
	String brand;
	String model;
	double price;
	String chasisNumber;
	double mileage;
	GearType gearType;
	Engine engine;
	BodyType bodyType;
	Customer customer;
	Movement movement;
	
	public Car() {}

	public Car(String brand, String model, double price, String chasisNumber) {
		this.brand = brand;
		this.model = model;
		this.price = price;
		this.chasisNumber = chasisNumber;
	}

	public void registerCarForUser(String userName, String phone, String licencePlate) {
		Customer customer = new Customer(userName, phone, licencePlate);
		this.customer = customer;
	}

	public void insertEngine(Engine engine) {
		this.engine = engine;
	}

	public void setGearBox(GearType gearType) {
		this.gearType = gearType;
	}

	public void setBodyType(BodyType bodyType) {
		this.bodyType = bodyType;
	}
	
	public boolean isCarOn() {
		return this.movement != null;
	}

	public void startTheCar() {
		Movement movement = new Movement(0, false);
		this.movement = movement;
	}

	public void stopTheCar() {
		if(movement.isHandBrake) {
			System.out.println("Hey! The Handbrake Is Already Applied!");
		} else if(movement.gearLevel.ordinal() != 0) {
			System.out.println("CAUTION! Hey Gear Level Is Still Not NEUTRAL");
		} else {
			movement = null;
		}
	}
	
	public void showDisplay() {
		try {
			this.movement.showStatus();
		} catch(Exception e) {
			System.out.println();
		}
	}

	public boolean isAT() {
		//return this.gearType.isAT();
		return true;
	}

	public void pressAccelerator(double pressure) {
		if(isAT()) { // Automatic System
			this.movement.applyAccelerator(pressure, true);
		}
		this.movement.applyAccelerator(pressure);
	}

	public void pressBrake(double pressure) {
		this.movement.applyBrake(pressure);
	}

	public void pressClutch(double pressure) {
		this.movement.applyClutch(pressure);
	}

	public void shiftGear(int n) {
		if(isAT()) {
			System.out.println("Sorry you are Automatic");
		} else if(this.movement == null) {
			System.out.println("CAUTION! Car Not Started Yet");
		} else {
			this.movement.setGearTOSpecific(n);
		}
	}

	public void shiftGear(boolean isUp) {
		if(!isAT()) {
			System.out.println("Sorry! you have Manual Gear");
		} else if(this.movement == null) {
			System.out.println("CAUTION! Car Not Started Yet");
		} else if(isUp) {
			this.movement.upShift();
		} else {
			this.movement.downShift();
		}
	}

	/*
	void updateMileage() {

	}
	*/
}