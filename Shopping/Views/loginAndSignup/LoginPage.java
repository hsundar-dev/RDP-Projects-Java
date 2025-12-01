package Views.loginAndSignup;
import Views.Admin.AdminHomePage;
import Views.Customer.CustomerHomePage;
import Views.Merchant.MerchantHomePage;
import Controllers.LoginController;
import Utils.*;

public class LoginPage {
    private static LoginPage instance;
    private static LoginController controller;

    private LoginPage() {}

    public static LoginPage getInstance() {
        if(instance == null) {
            instance = new LoginPage();
            controller = LoginController.getInstance();
        }
        return instance;
    }

    public void showLogin(int userChoice) {
        while(true) {
            String username = Input.getString("Enter the username: ");
            String password = Input.getString("Enter the password: ");
            boolean flag = switch(userChoice) {
                case 1 -> controller.loginAdmin(username, password);
                case 2 -> controller.loginCustomer(username, password);
                case 3 -> controller.loginMerchant(username, password);
                default -> false;
            };
            if(flag) {
                switch(userChoice) {
                    case 1 -> AdminHomePage.getInstance().showAdminHomePage();
                    case 2 -> CustomerHomePage.getInstance().showCustomerHomePage();
                    case 3 -> MerchantHomePage.getInstance().showMerchantHomePage();
                }
                return;
            } else {
                Output.showOutput("Username or Password Please Try Again!");
                boolean check = Input.getEitherOrInput("Simply Press Enter to Continue Or Type Anything and Press Enter to Exit: ");
                if(check) return;
            }
        }
    }
}
