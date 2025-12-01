package Views.Admin;
import java.util.ArrayList;
import java.util.HashMap;
import Controllers.UserController;
import Models.Customer;
import Models.Merchant;
import Utils.Input;
import Utils.Output;

public class UsersManagementPage {
    private static UsersManagementPage instance;

    private UsersManagementPage() {}

    public static UsersManagementPage getInstance() {
        if(instance == null) {
            instance = new UsersManagementPage();
        }
        return instance;
    }

    private void showSingleCustomer(Customer customer) {
        Output.showOutput("Customer Details");
        Output.showOutputF("%3s: %2s","Name", customer.getName());
        Output.showOutputF("\n%3s: %2s","Email", customer.getEmail());
        Output.showOutputF("\n%3s: %2s\n","Phone No", customer.getPhoneNum());
    }

    public void showSingleLineCustomer(Customer customer, int index) {
        StringBuilder builder = new StringBuilder();
        builder.append(index);
        builder.append(" - ");
        builder.append(customer.getName());
        builder.append(" | ");
        builder.append(customer.getEmail());
        builder.append(" | ");
        builder.append(customer.getPhoneNum());
        Output.showOutput(builder.toString());
    }

    public void showCustomer() {
        ArrayList<Customer> filterData = new ArrayList<>();
        HashMap<Integer, Customer> allCustomer = UserController.getInstance().getAllCustomer();
        int index = 0;
        int choice = 0;
        String name = Input.getString("Enter the name of the customer to search: ");
        for(Customer customer: allCustomer.values()) {
            if(customer.getName().toLowerCase().contains(name.toLowerCase())) {
                filterData.add(customer);
                showSingleLineCustomer(customer, index);
                index++;
            }
        }
        if(filterData.isEmpty()) {
            Output.showWarningOutput("There is no customer with the speciefied name");
            return;
        }
        while(true) {
            choice = Input.getInt("Enter -1 to Exit Or Enter the index of the order to get detailed view: ");
            if(choice == -1) {
                return;
            } else if(choice >= 0 && choice < index) {
                break;
            } else {
                Output.showErrorOutput("Incorrect Input Try Again!");
            }
        }
        showSingleCustomer(filterData.get(choice));
    }

    private void showSingleMerchant(Merchant merchant) {
        Output.showOutput("Merchant Details");
        Output.showOutputF("%3s: %2s","Name", merchant.getName());
        Output.showOutputF("\n%3s: %2s","Email", merchant.getEmail());
        Output.showOutputF("\n%3s: %2s","Phone No", merchant.getPhoneNum());
        Output.showOutputF("\n%3s: %2s","Shop Name", merchant.getShop().getName());
        Output.showOutputF("\n%3s: %2s\n","Shop Address", merchant.getShop().getAddress());
    }

    public void showSingleLineMerchant(Merchant merchant, int index) {
        StringBuilder builder = new StringBuilder();
        builder.append(index);
        builder.append(" - ");
        builder.append(merchant.getName());
        builder.append(" | ");
        builder.append(merchant.getEmail());
        builder.append(" | ");
        builder.append(merchant.getPhoneNum());
        Output.showOutput(builder.toString());
    }

    public void showMerchant() {
        ArrayList<Merchant> filterData = new ArrayList<>();
        HashMap<Integer, Merchant> allMerchant = UserController.getInstance().getAllMerchant();
        int index = 0;
        int choice = 0;
        String name = Input.getString("Enter the name of the Merchant to search: ");
        for(Merchant Merchant: allMerchant.values()) {
            if(Merchant.getName().toLowerCase().contains(name.toLowerCase())) {
                filterData.add(Merchant);
                showSingleLineMerchant(Merchant, index);
                index++;
            }
        }
        if(filterData.isEmpty()) {
            Output.showWarningOutput("There is no Merchant with the speciefied name");
            return;
        }
        while(true) {
            choice = Input.getInt("Enter -1 to Exit Or Enter the index of the order to get detailed view: ");
            if(choice == -1) {
                return;
            } else if(choice >= 0 && choice < index) {
                break;
            } else {
                Output.showErrorOutput("Incorrect Input Try Again!");
            }
        }
        showSingleMerchant(filterData.get(choice));
    }

    public void showUserManagementPage() {
        Output.showOutput("Welcom to User Management Page");
        while(true) {
            int choice  = Input.getInputMenu(
                "Customers",
                "Merchants"
            );
            if(choice == 0) {
                return;
            }
            switch(choice) {
                case 1 -> showCustomer();
                case 2 -> showMerchant();
            }
        }
    }
}
