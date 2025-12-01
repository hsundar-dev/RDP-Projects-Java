package car;

public class Movement {
	public enum GearLevel {
		NEUTRAL(0),
		LEVEL1(20),
		LEVEL2(40),
		LEVEL3(60),
		LEVEL4(80),
		LEVEL5(100),
		REVERSE(10);

		private int maxSpeed;
		private GearLevel(int maxSpeed) {
			this.maxSpeed = maxSpeed;
		}

		public int getMaxSpeed() {
			return maxSpeed;
		}

		public GearLevel next() {
			GearLevel[] vals = values();
			int ord = this.ordinal();
			return vals[(ord + 1) % vals.length];
		}

		public GearLevel previous() {
			GearLevel[] vals = values();
			int ord = this.ordinal();
			return vals[(ord - 1 + vals.length) % vals.length];
		}
	}
	
	
	GearLevel gearLevel;
	boolean isHandBrake;
	private double acceleratorPressure;
	private double brakePressure;
	private double clutchPressure;
	private double currentSpeed = 0;
	final int MAXGEARLEVEL = 6;
	
	public Movement() {}

	public Movement(int gearLevel, boolean isHandBrake) {
		this.gearLevel = GearLevel.values()[gearLevel];
		this.isHandBrake = isHandBrake;
	}

	private void increaseSpeed() {
		if(this.currentSpeed >= gearLevel.getMaxSpeed() * acceleratorPressure) return;
		this.currentSpeed = (gearLevel.getMaxSpeed() * acceleratorPressure); 
	}

	private void decreaseSpeed() {
		this.currentSpeed -= (gearLevel.getMaxSpeed() * brakePressure);
	}

	public void showStatus() throws InterruptedException {
		final String RESET = "\u001B[0m";
		final String GREEN = "\u001B[32m";
		final String BLUE = "\u001B[34m";
		final String RED= "\u001B[31m";
		final String YELLOW = "\u001B[33m";
		final String HIDE_CURSOR = "\u001B[?25l";
		final String SHOW_CURSOR = "\u001B[?25h";

		System.out.print(HIDE_CURSOR+"\r"+(acceleratorPressure > 0.1?GREEN:RED)+"A"+RESET+" "); //Accelerator
		System.out.print((brakePressure > 0.1?GREEN:RED)+"B"+RESET+" "); //Break
		System.out.print((clutchPressure > 0.5?GREEN:RED)+"C"+RESET+" "); //Clutch

		String color;

		// Now Speed
		if(currentSpeed <= 30) {
			color = GREEN;
		} else if(currentSpeed <= 60) {
			color = BLUE;
		} else if(currentSpeed <= 80) {
			color = YELLOW;
		} else {
			color = RED;
		}

		System.out.printf("%s%.2f%s kph  ", color, currentSpeed, RESET);
		// Assume gearLevel is of type GearLevel (enum)
		String gearSymbol = switch (gearLevel) {
			case NEUTRAL  -> "🅽";
			case LEVEL1   -> "①";
			case LEVEL2   -> "②";
			case LEVEL3   -> "③";
			case LEVEL4   -> "④";
			case LEVEL5   -> "⑤";
			case REVERSE  -> "®"; // emoji for reverse
			default       -> "❓";
		};

		System.out.print(gearSymbol+" "+SHOW_CURSOR);
		//System.out.println();
		Thread.sleep(750);
	}
	
	public void applyAccelerator(double pressure, boolean isAT) {
		if(isAT) {
			if(this.currentSpeed >= (gearLevel.getMaxSpeed() * 0.9)) {
				try {
					applyAccelerator(0.3);
					showStatus();
					applyClutch(0.6);
					showStatus();
					upShift();
					showStatus();
					applyClutch(0.3);
					showStatus();
				} catch(Exception e) {
					System.out.println("Summa");
				}
			}
			applyAccelerator(pressure);
		} else {
			applyAccelerator(pressure);
		}
	}

	public void applyAccelerator(double pressure) {
		if(pressure < 0 && pressure > 1) {
			System.out.println("PRESSURE SHOULD BE IN THE RANGE(0,1)");
		}
		this.acceleratorPressure = pressure;
		if(clutchPressure > 0.5) {
			System.out.println("CAUTION! CLUTCH ALREADY APPLIED RELEASE AND DRIVE");
		}
		increaseSpeed();
	}

	public void applyBrake(double pressure) {
		if(pressure < 0 && pressure > 1) {
			System.out.println("PRESSURE SHOULD BE IN THE RANGE(0,1)");
		}
		this.brakePressure = pressure;
		decreaseSpeed();
	}

	public void applyClutch(double pressure) {
		if(pressure < 0 && pressure > 1) {
			System.out.println("PRESSURE SHOULD BE IN THE RANGE(0,1)");
		}
		this.clutchPressure = pressure;
		if(acceleratorPressure > 0.5) {
			System.out.println("CAUTION! ACCELERATOR ALREADY APPLIED RELEASE AND APPLY CLUTCH");
		}
	}

	public void upShift() {
		if(gearLevel.ordinal() == MAXGEARLEVEL) {
			System.out.println("GEAR MAX LEVEL REACHED");
		} else {
			gearLevel = gearLevel.next();
		}
	}

	public void downShift() {
		if(gearLevel.ordinal() == 0) {
			System.out.println("GEAR IS ALREADY IN NEUTRAL");
		} else {
			gearLevel = gearLevel.previous();
		}
	}

	public void setGearTOSpecific(int n) {
		if(clutchPressure < 0.5) {
			System.out.println("CLUTCH MUST BE APPLIED TO SHIFT GEARS");
		}
		if(n >= 0 && n <= MAXGEARLEVEL) {
			gearLevel = GearLevel.values()[n];
		} else {
			System.out.println("INVALID GEAR VALUE");
		}
	}
	
	public void releaseHandBrake() {
		this.isHandBrake = false;
	}
	
	public void putHandBrake() {
		this.isHandBrake = true;
	}
}