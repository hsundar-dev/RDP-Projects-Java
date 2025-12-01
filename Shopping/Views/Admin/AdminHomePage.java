package Views.Admin;
import Utils.Input;
import Utils.Output;

public class AdminHomePage {
    public static AdminHomePage instance;

    private AdminHomePage() {}

    public static AdminHomePage getInstance() {
        if(instance == null) {
            instance = new AdminHomePage();
        }
        return instance;
    }

    public void showAdminHomePage() {
        Output.showOutput("Welcome to Admin Home Page");
        while(true) {
            int choice = Input.getInputMenu(
                "Transactions",
                "User Management"
            );
            if(choice == 0) {
                return;
            }
            switch(choice) {
                case 1 -> AdminOrdersPage.getInstance().showOrderDetail();
                case 2 -> UsersManagementPage.getInstance().showUserManagementPage();
            }
        }
    }
}
