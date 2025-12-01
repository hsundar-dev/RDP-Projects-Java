package Core;

import java.util.HashMap;

import Models.Admin;
import Models.Customer;
import Models.Merchant;
import Models.Product;
import Models.Shop;

public class DataSeed {
    private static DataSeed instance;

    private DataSeed() {}

    public static DataSeed getInstance() {
        if(instance == null) {
            instance = new DataSeed();
        }
        return instance;
    }

    public HashMap<Integer, Admin> getAdminData() {
        HashMap<Integer, Admin> data = new HashMap<>();
        Admin newUser = new Admin();
        newUser.setName("Admin");
        newUser.setEmail("admin@gmail.com");
        newUser.setPhoneNum("45678912365");
        newUser.setUserName("admin");
        newUser.setPassword("password");
        data.put(newUser.getId(), newUser);
        return data;
    }

    public HashMap<Integer, Customer> getCustomerData() {
        HashMap<Integer, Customer> data = new HashMap<>();
        Customer newCustomer = new Customer();
        newCustomer.setName("Customer");
        newCustomer.setEmail("customer@gmail.com");
        newCustomer.setPhoneNum("4567894565454");
        newCustomer.setUserName("customer");
        newCustomer.setPassword("password");
        data.put(newCustomer.getId(), newCustomer);
        return data;
    }

    public HashMap<Integer, Merchant> getMerchantData() {
        HashMap<Integer, Merchant> data = new HashMap<>();
        Merchant newMerchant = new Merchant();
        newMerchant.setName("Merchant");
        newMerchant.setEmail("merchant@gmail.com");
        newMerchant.setPhoneNum("568923568952");
        newMerchant.setUserName("merchant");
        newMerchant.setPassword("password");
        Shop newShop = new Shop();
        newShop.setName("New Shop");
        newShop.setAddress("3A, New State");
        newMerchant.setShop(newShop);
        data.put(newMerchant.getId(), newMerchant);
        return data;
    }

    public HashMap<Integer, Product> getProductData() {
        HashMap<Integer, Product> data = new HashMap<>();
        Product newProduct = new Product();
        newProduct.setMerchId(0);
        newProduct.setTitle("Samsung Galaxy S24 Ultra 5G AI Smartphone");
        HashMap<String, String> specs = new HashMap<>();
        specs.put("Brand", "Samsung");
        specs.put("Color", "Titanium Gray");
        specs.put("Ram", "12 GB");
        specs.put("Rom", "256 GB");
        specs.put("CPU Model", "Snapdragon 8 Gen 3");
        specs.put("CPU Speed", "3.39 GHz");
        newProduct.setSpecs(specs);
        newProduct.setPrice(134999);
        newProduct.setDiscount(44);
        newProduct.setStock(5);
        data.put(newProduct.getId(), newProduct);

        newProduct = new Product();
        newProduct.setMerchId(0);
        newProduct.setTitle("Apple Iphone 15");
        specs = new HashMap<>();
        specs.put("Brand", "Apple");
        specs.put("Operating System", "IOS");
        specs.put("Rom", "128 GB");
        newProduct.setSpecs(specs);
        newProduct.setPrice(69900);
        newProduct.setDiscount(31);
        newProduct.setStock(10);
        data.put(newProduct.getId(), newProduct);

        return data;
    }
}
