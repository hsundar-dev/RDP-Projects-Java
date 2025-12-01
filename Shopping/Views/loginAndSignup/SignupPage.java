package Views.loginAndSignup;
import Controllers.SignupController;
import Models.*;
import Utils.Input;
import Utils.Output;
import Views.Admin.AdminHomePage;
import Views.Customer.CustomerHomePage;
import Views.Merchant.MerchantHomePage;

public class SignupPage {
    private static SignupPage instance;
    private static SignupController controller;

    private SignupPage() {}

    public static SignupPage getInstance() {
        if(instance == null) {
            instance = new SignupPage();
            controller = SignupController.getInstance();
        }
        return instance;
    }

    public void showSignup(int userChoice) {
        boolean flag = switch(userChoice) {
            case 1 -> getAdminDetails();
            case 2 -> getCustomerDetails();
            case 3 -> getMerchantDetails();
            default -> false;
        };
        if(flag) {
            switch(userChoice) {
                case 1 -> AdminHomePage.getInstance().showAdminHomePage();
                case 2 -> CustomerHomePage.getInstance().showCustomerHomePage();
                case 3 -> MerchantHomePage.getInstance().showMerchantHomePage();
            };
        }
    }

    public User getGeneralDetails(User newUser) {
        newUser.setName(Input.getString("Enter your name: "));
        newUser.setEmail(Input.getString("Enter your email: "));
        newUser.setPhoneNum(Input.getString("Enter your phonenum: "));
        newUser.setUserName(Input.getString("Enter your username: "));
        newUser.setPassword(Input.getString("Enter your password: "));
        return newUser;
    }

    public boolean getAdminDetails() {
        while (true) {
            User user = getGeneralDetails(new Admin());
            Admin newUser = (Admin) user;
            if(controller.signupAdmin(newUser)) {
                return true;
            } else {
                Output.showWarningOutput("Sorry Username Already Exist Try Again");
                boolean check = Input.getEitherOrInput("Press (Enter) to Exit Or Type Anything and Press Enter to Try Again: ");
                if(check) return false;
            }
        }
    }

    public boolean getCustomerDetails() {
        while (true) {
            User user = getGeneralDetails(new Customer());
            Customer newUser = (Customer) user;
            if(controller.signupCustomer(newUser)) {
                return true;
            } else {
                Output.showWarningOutput("Sorry Username Already Exist Try Again");
                boolean check = Input.getEitherOrInput("Simply Press Enter to Exit Or Type Anything and Press Enter to Try Again: ");
                if(check) return false;
            }
        }
    }

    public boolean getMerchantDetails() {
        while (true) {
            User user = getGeneralDetails(new Merchant());
            Merchant newUser = (Merchant) user;
            // Shop Details Exclusive for Merchant
            Shop newShop = new Shop();
            newShop.setName(Input.getString("Enter name of the shop: "));
            newShop.setAddress(Input.getString("Enter address of the shop: "));
            newUser.setShop(newShop);
            if(controller.signupMerchant(newUser)) {
                return true;
            } else {
                Output.showWarningOutput("Sorry Username Already Exist Try Again");
                boolean check = Input.getEitherOrInput("Simply Press Enter to Exit Or Type Anything and Press Enter to Try Again: ");
                if(check) return false;
            }
        }
    }
}



