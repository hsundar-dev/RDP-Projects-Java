package Views.Customer;
import java.util.ArrayList;
import Controllers.CartController;
import Controllers.ProductsController;
import Core.SharedPrefs;
import Models.Cart;
import Models.Customer;
import Models.Product;
import Utils.Input;
import Utils.Output;
import Views.Merchant.ProductsPage;

public class CustomerHomePage {
    public static CustomerHomePage instance;

    private CustomerHomePage() {}

    public static CustomerHomePage getInstance() {
        if(instance == null) {
            instance = new CustomerHomePage();
        }
        return instance;
    }

    public Product searchAndFilterProduct() {
        ArrayList<String> fields = new ArrayList<>();
        while(true) {
            if(fields.size() == 0) {
                String field = Input.getString("Enter the Field name to Search: ");
                fields.add(field);
            } else {
                String field = Input.getString("Press Enter to Skip or Enter the another criteria: ");
                if(field.trim().isEmpty()) {
                    break;
                }
                fields.add(field);
            }
        }
        ArrayList<Product> filteredProducts = ProductsController.getInstance().search(fields);
        if(filteredProducts.isEmpty()) {
            return null;
        }
        int index = 0;
        for(Product product: filteredProducts) {
            Output.showOutput(index+" - "+product.toString());
            index++;
        }
        int choice = 0;
        while(true) {
            choice = Input.getInt("Enter the Index of the Product You Want to Select: ");
            if(choice >= 0 && choice < index) {
                return filteredProducts.get(choice);
            } else {
                Output.showWarningOutput("Incorrect Input! Try Again");
            }
        }
    }

    public void searchAndGetProduct() {
        Product product = searchAndFilterProduct();
        if(product == null) {
            Output.showErrorOutput("Sorry there is no product for the specific criteria");
            return;
        }
        if(product.getStock() == 0) {
            Output.showWarningOutput("Sorry That piece is not available right now");
            return;
        }
        ProductsPage.getInstance().showSingleProduct(product);
        int count = 0;
        while(true) {
            count = Input.getInt("Enter 0 to (Skip) or Enter the Count you wanted to add it to the Cart: ");
            if(count > product.getStock()) {
                Output.showWarningOutput("Sorry There is not any adequate stocks for your requirement");
            } else if(count < 0) {
                Output.showWarningOutput("Incorrect count, Please Try Again!");
            } else if(count == 0) {
                return;
            } else {
                break;
            }
        }
        int remain = product.getStock() - count;
        product.setStock(remain);
        ProductsController.getInstance().updateProduct(product);        
        Customer customer = SharedPrefs.getPrefs().getUser();
        Cart newCart = new Cart();
        newCart.setProductId(product.getId());
        newCart.setCustomerId(customer.getId());
        newCart.setCount(count);
        CartController.getInstance().addCartEntry(newCart);
    }



    public void showCustomerHomePage() {
        Output.showOutput("Welcome to the customer home page");
        while(true) {
            int choice = Input.getInputMenu(
                "Search Products",
                "Manage Cart",
                "Manage Orders"
            );
            if(choice == 0) return;
            switch(choice) {
                case 1 -> searchAndGetProduct();
                case 2 -> CustomerCartPage.getInstance().showCartPage();
                case 3 -> CustomerOrderPage.getInstance().showOrderPage();
            }
        }
    }
}
