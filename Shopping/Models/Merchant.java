package Models;

public class Merchant extends User {
    private int id; 
    private Shop shop;

    private static int idGen = 0;

    public Merchant() {
        this.id = idGen++;
    }

    public int getId() {
        return id;
    }

    public void setShop(Shop shop) {
        this.shop = shop;
    }
    public Shop getShop() {
        return shop;
    }
}
