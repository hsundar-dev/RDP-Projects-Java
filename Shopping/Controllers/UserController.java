package Controllers;

import java.util.HashMap;

import Core.DB;
import Models.Admin;
import Models.Customer;
import Models.Merchant;

public class UserController {
    private static UserController instance;

    private UserController() {}

    public static UserController getInstance() {
        if(instance == null) {
            instance = new UserController();
        }
        return instance;
    }

    public HashMap<Integer, Merchant> getAllMerchant() {
        return DB.getInstance().merchants;
    }

    public HashMap<Integer, Customer> getAllCustomer() {
        return DB.getInstance().customers;
    }

    public Merchant getMerchant(int merchId) {
        return DB.getInstance().merchants.get(merchId);
    }

    public Customer getCustomer(int customerId) {
        return DB.getInstance().customers.get(customerId);
    }

    public Admin getAdmin(int adminId) {
        return DB.getInstance().admins.get(adminId);
    }
}
