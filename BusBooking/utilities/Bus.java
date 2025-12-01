package utilities;

public class Bus {
	private int id;
	private String busOperatorUserName;
	private static int count=0;
	private String busBrand;
	private String busNoPlate;
	private BusType busType;
	private int noSeats;
	private boolean isAc;
	private Place fromPlace;
	private Place toPlace;
	
	public void setId() {
		this.id = count++;
	}
	public int getId() {
		return this.id;
	}
	
	public void setBusOperatorUserName(String name) {
		this.busOperatorUserName = name;
	}
	public String getBusOperatorUserName() {
		return this.busOperatorUserName;
	}
	
	public void setBusBrand(String brand) {
		this.busBrand = brand;
	} 
	public String getBusBrand() {
		return this.busBrand;
	}
	
	public void setBusNoPlate(String noPlate) {
		this.busNoPlate = noPlate;
	}
	public String getBusNoPlate() {
		return this.busNoPlate;
	}
	
	public void setBusType(BusType busType) {
		this.busType = busType;
	}
	public BusType getBusType() {
		return this.busType;
	}
	
	public void setNoSeats(int noSeats) {
		this.noSeats = noSeats;
	}
	public int getNoSeats() {
		return this.noSeats;
	}
	
	public void setIsAc(boolean isAc) {
		this.isAc = isAc;
	}
	public boolean getIsAc() {
		return this.isAc;
	}
	
	public void setFromPlace(Place fromPlace) {
		this.fromPlace = fromPlace;
	}
	public Place getFromPlace() {
		return this.fromPlace;
	}
	
	public void setToPlace(Place toPlace) {
		this.toPlace = toPlace;
	}
	public Place getToPlace() {
		return this.toPlace;
	}
}