package Core;
import java.util.HashMap;
import Models.*;

public class DB {
    private static DB instance;

    private DB() {}

    public static DB getInstance() {
        if(instance == null) {
           instance = new DB();
           instance.loadDefaultData();
        }
        return instance;
    }

    public HashMap<Integer, Admin> admins = new HashMap<>();
    public HashMap<Integer, Customer> customers = new HashMap<>();
    public HashMap<Integer, Merchant> merchants = new HashMap<>();
    public HashMap<Integer, Product> products = new HashMap<>();
    public HashMap<Integer, Cart> carts = new HashMap<>();
    public HashMap<Integer, Order> orders = new HashMap<>();
    
    public void loadDefaultData() {
        admins = DataSeed.getInstance().getAdminData();
        customers = DataSeed.getInstance().getCustomerData();
        merchants = DataSeed.getInstance().getMerchantData();
        products = DataSeed.getInstance().getProductData();
    }
}
