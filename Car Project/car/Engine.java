package car;

public class Engine {
	public enum Fuel {
		PETROL,
		DIESEL,
		CNG,
		HYBRID,
		EV;
	}

	public enum CylinderAlignment {
		INLINE_ENGINE,
		V_ENGINE,
		FLAT_BOXER_ENGINE,
		W_ENGINE,
		WANKEL_ENGINE;
	}

	String engineNumber;
	Fuel fuelType;
	CylinderAlignment cylinderAlign;
	double horsePower;
	
	public Engine() {}
	
	public Engine(String engineNumber, Fuel fuelType, CylinderAlignment cylinderAlign, double horsePower) {
		this.engineNumber = engineNumber;
		this.fuelType = fuelType;
		this.cylinderAlign = cylinderAlign;
		this.horsePower = horsePower;
	}
}