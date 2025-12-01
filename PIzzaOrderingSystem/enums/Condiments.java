package enums;

public enum Condiments {
    OREGANO("Organo"),
    CHILIFLAKES("Chili Flakes"),
    PIZZASAUCE("Pizza Sauce"),
    TANGYSAUCE("Tangy Sauce"),
    CHEESEDIP("Cheese Dip"),
    MAYONNAISE("Mayonnaise"),
    BARBECUESAUCE("Barbecue Sauce"),
    GARLICSAUCE("Garlic Sauce"),
    HOTSAUCE("Hot Sauce");
	 
    private String name;
    
	private Condiments(String name) {
		this.name = name; 
	}
    
	public String getName() { 
		return name;
	}
}