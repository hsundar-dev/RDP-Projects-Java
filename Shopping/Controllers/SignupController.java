package Controllers;
import java.util.HashMap;

import Core.DB;
import Core.SharedPrefs;
import Models.*;

public class SignupController {
    public static SignupController instance;

    private SignupController() {}

    public static SignupController getInstance() {
        if(instance == null) {
            instance = new SignupController();
        }
        return instance;
    }

    public boolean signupAdmin(Admin newAdmin) {
        HashMap<Integer, Admin> data = DB.getInstance().admins;
        for(Admin admin: data.values()) {
            if(admin.checkUsername(newAdmin.getUserName())) {
                return false;
            }
        }
        DB.getInstance().admins.put(newAdmin.getId(), newAdmin);
        SharedPrefs.getPrefs().setIsAuthenticated(true);
        SharedPrefs.getPrefs().setUser(newAdmin);
        return true;
    }

    public boolean signupCustomer(Customer newCustomer) {
        HashMap<Integer, Customer> data = DB.getInstance().customers;
        for(Customer customer: data.values()) {
            if(customer.checkUsername(newCustomer.getUserName())) {
                return false;
            }
        }
        DB.getInstance().customers.put(newCustomer.getId(), newCustomer);
        SharedPrefs.getPrefs().setIsAuthenticated(true);
        SharedPrefs.getPrefs().setUser(newCustomer);
        return true;
    }

    public boolean signupMerchant(Merchant newMerchant) {
        HashMap<Integer, Merchant> data = DB.getInstance().merchants;
        for(Merchant merchant: data.values()) {
            if(merchant.checkUsername(newMerchant.getUserName())) {
                return false;
            }
        }
        DB.getInstance().merchants.put(newMerchant.getId(), newMerchant);
        SharedPrefs.getPrefs().setIsAuthenticated(true);
        SharedPrefs.getPrefs().setUser(newMerchant);
        return true;
    }
}
