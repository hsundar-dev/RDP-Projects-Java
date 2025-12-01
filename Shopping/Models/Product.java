package Models;

import java.util.HashMap;

import Utils.Colors;

public class Product {
    private int id;
    private int merchId;
    private String title;
    private HashMap<String, String> specs;
    private int price;
    private double discount;
    private int stock;

    private static int idGen = 0;
    public Product() {
        this.id = idGen++;
    }

    public int getId() {
        return id;
    }

    public int getMerchId() {
        return merchId;
    }
    public void setMerchId(int merchId) {
        this.merchId = merchId;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public HashMap<String, String> getSpecs() {
        return specs;
    }
    public void setSpecs(HashMap<String, String> specs) {
        this.specs = specs;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getFinalPrice() {
        double finalPrice = price - (price * discount / 100);
        return finalPrice;
    }

    // Special Operations
    public boolean checkMatch(String field) {
        String lowTitle = this.title.trim().toLowerCase();
        String lowField = field.trim().toLowerCase();
        if(lowTitle.contains(lowField)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(title+" | ");
        builder.append(price+" ₹ | ");
        builder.append(Colors.RED+"-"+discount+" %"+Colors.RESET+" | ");
        builder.append(Colors.GREEN+getFinalPrice()+" ₹"+Colors.RESET+" | ");
        builder.append(stock+" pieces");
        return builder.toString();
    }

    public String toStringCustomer() {
        StringBuilder builder = new StringBuilder();
        builder.append(title+" | ");
        builder.append(price+" ₹ | ");
        builder.append(Colors.RED+"-"+discount+" %"+Colors.RESET+" | ");
        builder.append(Colors.GREEN+getFinalPrice()+" ₹"+Colors.RESET);
        return builder.toString();
    }
}
