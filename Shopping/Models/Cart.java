package Models;

public class Cart {
    private int id;
    private int customerId;
    private int productId;
    private int count;

    private static int idGen = 0;
    public Cart() {
        this.id = idGen++;
    }

    public Cart(int id) {
        this.id = id;
    }
    
    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }
}
