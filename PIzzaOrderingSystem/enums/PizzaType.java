package enums;

public enum PizzaType {
    MARGHERITA("Margherita"),
    PEPPYPANNER("Peppy Panner"),
    FARMHOUSE("Farmhouse"),
    MEXICANGREENWAVE("Mexican Green Wave"),
    CHICKENPEPPERONI("Chicken Pepperoni"),
    PEPPERBARBECUECHICKEN("Pepper Barbecue Chicken");
     
	private String name;
    
	PizzaType(String name) {
		this.name = name;
	}
    
	public String getName() {
		return name;
	}
}