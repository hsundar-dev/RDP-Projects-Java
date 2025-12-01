package Models;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    private int id;
    private int count;
    private int productId;
    private int customerId;
    private int merchantId;
    private double itemSubtotal;
    private double grandTotal;
    private String address;
    private OrderLevel orderLevel;
    private PaymentMode paymentMode;
    private boolean isPaymentDone;
    private LocalDateTime dateOfOrder;

    private static int idGen = 0;
    public Order() {
        this.id = idGen++;
        this.dateOfOrder = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }

    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public LocalDateTime getDateOfOrder() {
        return dateOfOrder;
    }
    public String getDateOfOrderString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd | HH:mm:a");
        String date = this.dateOfOrder.format(formatter);
        return date;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public OrderLevel getOrderLevel() {
        return orderLevel;
    }
    public void setOrderLevel(OrderLevel orderLevel) {
        this.orderLevel = orderLevel;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }
    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }
    
    public boolean getIsPaymentDone() {
        return this.isPaymentDone;
    }
    public void setIsPaymentDone(boolean isDone) {
        this.isPaymentDone = isDone;
    }

    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getMerchantId() {
        return merchantId;
    }
    public void setMerchantId(int merchantId) {
        this.merchantId = merchantId;
    }

    public double getItemSubtotal() {
        return itemSubtotal;
    }
    public void setItemSubtotal(double itemSubtotal) {
        this.itemSubtotal = itemSubtotal;
    }
    public double getGrandTotal() {
        return grandTotal;
    }
    public void setGrandTotal(double grandTotal) {
        this.grandTotal = grandTotal;
    }
}
