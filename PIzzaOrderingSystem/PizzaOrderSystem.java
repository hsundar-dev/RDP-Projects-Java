import enums.*;

public class PizzaOrderSystem {
    private int orderId;
    private Customer customer;
    private PizzaType pizzaType;
    private PizzaSize pizzaSize;
    private Condiments[] selectedCondiments;
    private double discount;
    private double price;
    private boolean isDelivery;
    private boolean isCompleted;
    
    public class Customer {
        String customerName;
        long phoneNumber;
        String address;

        Customer(String name, long phno, String address) {
            this.customerName = name;
            this.phoneNumber = phno;
            this.address = address;
        }
    }
	
	// Getter and Setters
    public boolean setCustomer(Customer customer) {
        this.customer = customer;
		return true;
    }
    public Customer getCustomer() {
        return this.customer;
    }

	public boolean setPizzaType(PizzaType pizzaType) {
		this.pizzaType = pizzaType;
		return true;
	}
	public PizzaType getPizzaType() {
		return this.pizzaType;
	}
	
	public boolean setPizzaSize(PizzaSize pizzaSize) {
		this.pizzaSize = pizzaSize;
		return true;
	}
	public PizzaSize getPizzaSize() {
		return this.pizzaSize;
	}
	
	public boolean setDiscount(double discount) {
		this.discount = discount;
		return true;
	}
	public double getDiscount() {
		return this.discount;
	}
	
	public boolean setPrice(double price) {
		this.price = price;
		return true;
	}
	public double getPrice() {
		return this.price;
	}
	
	public boolean setIsDelivery(boolean isDelivery) {
		this.isDelivery = isDelivery;
		return true;
	}
	public boolean getIsDelivery() {
		return this.isDelivery;
	}
	
	public boolean setIsCompleted(boolean isCompleted) {
		this.isCompleted = isCompleted;
		return true;
	}
	public boolean getIsCompleted() {
		return this.isCompleted;
	}
}