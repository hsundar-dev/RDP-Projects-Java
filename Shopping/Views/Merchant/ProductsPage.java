package Views.Merchant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

import Controllers.ProductsController;
import Core.SharedPrefs;
import Models.*;
import Utils.Colors;
import Utils.Input;
import Utils.Output;

public class ProductsPage {
    public static ProductsPage instance;

    private ProductsPage() {}

    public static ProductsPage getInstance() {
        if(instance == null) {
            instance = new ProductsPage();
        }
        return instance;
    }

    public void addProduct() {
        Merchant merchant = SharedPrefs.getPrefs().getUser();
        int merchId = merchant.getId();
        Product newProduct = new Product();
        newProduct.setMerchId(merchId);
        newProduct.setTitle(Input.getString("Enter the title of the product: "));    
        newProduct.setSpecs(getSpecs());
        newProduct.setPrice(Input.getInt("Enter the price of the product: "));
        newProduct.setDiscount(Input.getDouble("Enter the discout given to the product: "));
        newProduct.setStock(Input.getInt("Enter the number of stocks: "));
        ProductsController.getInstance().createProduct(newProduct);
        Output.showSuccessOutput("The Products have been added Successfully");
    }

    public HashMap<String, String> getSpecs() {
        HashMap<String, String> specs = new HashMap<>();
        while(true) {
            String key = Input.getString("Enter the Specification Key: ");
            String value = Input.getString("Enter the value for the above key: ");
            specs.put(key, value);
            boolean flag = Input.getEitherOrInput("Press Enter to Add Up or Type 'N' and Press Enter to Exit: ");
            if(!flag) {
                return specs;
            }
        }
    }

    public void editProduct() {
        Product product = searchAndFilterProduct();
        if(product == null) {
            Output.showErrorOutput("There is no product available for search criteria");
            return;
        }
        String title = Input.getString("(Title) Press Enter to Skip or Enter Title and Press Enter: ");
        int price = Input.getInt("(Price) Enter 0 to Skip or Enter Price and Press Enter: ");
        double discount = Input.getDouble("(Discount) Enter 0 to Skip or Enter Discount and Press Enter: ");
        if(!title.trim().isEmpty()) {
            product.setTitle(title);
        }
        if(price != 0) {
            product.setPrice(price);
        }
        if(discount != 0) {
            product.setDiscount(discount);
        }
        ProductsController.getInstance().updateProduct(product);
        Output.showSuccessOutput("The product edited successfully");
    }

    public void deleteProduct() {
        Product product = searchAndFilterProduct();
        if(product == null) {
            Output.showErrorOutput("There is no product available for search criteria");
            return;
        }
        Output.showWarningOutput("This is Undoable Job Please Ensure The Product Selected");
        Output.showInfoOutput(product.toString());
        while(true) {
            String del = Input.getString("Press Enter to Cancel or Enter 'DELETE' to Delete: ");
            if("DELETE".equals(del)) { 
                ProductsController.getInstance().deleteProduct(product.getId());
                break;
            } else if(del.trim().isBlank()) {
                return;
            } else {
                Output.showWarningOutput("Incorrect Input Please Try Again Carefully!");
            }
        }
        Output.showSuccessOutput("The product deleted successfully");
    }

    public void showSingleProduct(Product product) {
        Output.showOutput(Colors.BOLD+product.getTitle()+Colors.RESET);
        HashMap<String, String> specs = product.getSpecs();
        Set<String> keys = specs.keySet();
        for(String key: keys) {
            Output.showOutput(key+": "+specs.get(key));
        }
        double actualPrice = product.getPrice() - (product.getPrice() * (product.getDiscount() / 100));
        Output.showOutput(Colors.YELLOW+"(-"+product.getDiscount()+" %) "+Colors.RESET+" = "+Colors.GREEN+actualPrice+" ₹"+Colors.RESET);
        Output.showOutput(Colors.RED+Colors.STRIKE+product.getPrice()+" ₹"+Colors.RESET);
        Output.showOutput(product.getStock()+" stocks Available");
    }

    public void getProductDetail() {
        Product product = searchAndFilterProduct();
        if(product == null) {
            Output.showErrorOutput("There is no product available for search criteria");
            return;
        }
        showSingleProduct(product);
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
        Merchant merchant = SharedPrefs.getPrefs().getUser();
        ArrayList<Product> filteredProducts = ProductsController.getInstance().search(fields, merchant.getId());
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

    public void showAllMyProducts() {
        Merchant merchant = SharedPrefs.getPrefs().getUser();
        ArrayList<Product> filteredData = ProductsController.getInstance().search(merchant.getId());
        if(filteredData.isEmpty()) {
            Output.showErrorOutput("There is no product available");
            return;
        }
        for(Product product: filteredData) {
            Output.showOutput(product.toString());
        }
    }

    public void showProductsHomePage() {
        Output.showOutput("Welcome to Products Page, Where you can manage Products");
        while(true) {
            int choice = Input.getInputMenu(
                "Add Product",
                "Edit product",
                "Delete product",
                "Get product detail",
                "Get All My Products"
            );  
            if(choice == 0) {
                break;
            }
            switch(choice) {
                case 1 -> addProduct();
                case 2 -> editProduct();
                case 3 -> deleteProduct();
                case 4 -> getProductDetail();
                case 5 -> showAllMyProducts();
            }
        }
    }
}
