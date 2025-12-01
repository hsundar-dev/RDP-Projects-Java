package Controllers;
import java.util.*;

import Core.DB;
import Models.Product;

public class ProductsController {
    public static ProductsController instance;

    private ProductsController() {}

    public static ProductsController getInstance() {
        if(instance == null) {
            instance = new ProductsController();
        }
        return instance;
    }

    public HashMap<Integer, Product> getAllProducts() {
        return DB.getInstance().products;
    }

    public Product getProduct(int productId) {
        return DB.getInstance().products.get(productId);
    }

    public void createProduct(Product product) {
        DB.getInstance().products.put(product.getId(), product);
    }

    public void updateProduct(Product product) {
        DB.getInstance().products.replace(product.getId(), product);
    }

    public void deleteProduct(int productId) {
        DB.getInstance().products.remove(productId);
    }

    public ArrayList<Product> search(int merchId) {
        ArrayList<Product> filteredData = new ArrayList<>();
        HashMap<Integer, Product> data = DB.getInstance().products;
        for(Product product: data.values()) {
            if(product.getMerchId() == merchId) {
                filteredData.add(product);
            }
        }
        return filteredData;
    }

    public ArrayList<Product> search(ArrayList<String> fields) {
        ArrayList<Product> filteredData = new ArrayList<>();
        HashMap<Integer, Product> data = DB.getInstance().products;
        for(Product product: data.values()) {
            for(String field: fields) {
                if(product.checkMatch(field)) {
                    filteredData.add(product);
                }
            }
        }
        return filteredData;
    }

    public ArrayList<Product> search(ArrayList<String> fields, int merchId) {
        ArrayList<Product> filteredData = new ArrayList<>();
        HashMap<Integer, Product> data = DB.getInstance().products;
        for(Product product: data.values()) {
            for(String field: fields) {
                if(product.checkMatch(field) && merchId == product.getMerchId()) {
                    filteredData.add(product);
                }
            }
        }
        return filteredData;
    }
}
