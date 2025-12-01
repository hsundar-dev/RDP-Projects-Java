package Controllers;
import Models.*;
import java.util.*;

import Core.DB;
import Core.SharedPrefs;

public class LoginController {
    public static LoginController instance;

    private LoginController() {}

    public static LoginController getInstance() {
        if(instance == null) {
            instance = new LoginController();
        }
        return instance;
    }

    public boolean loginAdmin(String username, String password) {
        HashMap<Integer, Admin> data = DB.getInstance().admins;
        for(Admin admin: data.values()) {
            if(admin.authorize(username, password)) {
                SharedPrefs.getPrefs().setIsAuthenticated(true);
                SharedPrefs.getPrefs().setUser(admin);
                return true;
            }
        }
        return false;
    }

    public boolean loginCustomer(String username, String password) {
        HashMap<Integer, Customer> data = DB.getInstance().customers;
        for(Customer cust: data.values()) {
            if(cust.authorize(username, password)) {
                SharedPrefs.getPrefs().setIsAuthenticated(true);
                SharedPrefs.getPrefs().setUser(cust);
                return true;
            }
        }
        return false;
    }

    public boolean loginMerchant(String username, String password) {
        HashMap<Integer, Merchant> data = DB.getInstance().merchants;
        for(Merchant merch: data.values()) {
            if(merch.authorize(username, password)) {
                SharedPrefs.getPrefs().setIsAuthenticated(true);
                SharedPrefs.getPrefs().setUser(merch);
                return true;
            }
        }
        return false;
    }
}
