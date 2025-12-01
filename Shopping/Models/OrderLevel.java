package Models;

public enum OrderLevel {
    REJECTED("Order is Rejected by Seller"),
    WAITING("Order is waiting for approval"),
    PICKUP("Picked Up By Delivery Partner"),
    TRANSIT("Product in Transit"),
    ARRIVAL("Product Arrived At Destination"),
    DELIVERY("Order is Out for Delivery"),
    DELIVERED("Order is Delivered");

    private String value;

    OrderLevel(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
