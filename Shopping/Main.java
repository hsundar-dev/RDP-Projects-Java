import Core.*;
import Utils.*;
import Views.loginAndSignup.*;

public class Main {
    public static void getLoginOrSignup(int userChoice) {
        int choice = Input.getInputMenu(
            "Login", "Signup"
        );

        if(choice == 0) {
            return;
        }
        
        switch(choice) {
            case 1 -> LoginPage.getInstance().showLogin(userChoice);
            case 2 -> SignupPage.getInstance().showSignup(userChoice);
        }
    }

    public static void main(String[] args) {
        DB.getInstance();
        Output.showOutput("Welcome to Samaan Store");
        while(true) {
            int choice = Input.getInputMenu("Admin", "Customer", "Merchant");
            if(choice > 0) {
                getLoginOrSignup(choice);
            } else {
                return;
            }
        }
    }
}
