package Views.Merchant;
import Utils.Input;
import Utils.Output;

public class MerchantHomePage {
    public static MerchantHomePage instance;

    private MerchantHomePage() {}

    public static MerchantHomePage getInstance() {
        if(instance == null) {
            instance = new MerchantHomePage();
        }
        return instance;
    }

    public void showMerchantHomePage() {
        Output.showOutput("Welcome to Merchant Home Page!");
        while(true) {
            int choice = Input.getInputMenu(
                "Manage Products",
                "Manage Orders"
            );
            if(choice == 0) {
                return;
            }
            switch(choice) {
                case 1 -> ProductsPage.getInstance().showProductsHomePage();
                case 2 -> MerchantOrderPage.getInstance().showOrderPage();
            }
        }
    }
}
