package Models;

public enum PaymentMode {
    CASHONDELIVERY("Cash On Delivery"),
    UPI("UPI"),
    NETBANKING("Net Banking"),
    CREDITCARD("Credit Card");

    private String value;

    private PaymentMode(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
