package Views.Customer;
import java.util.ArrayList;
import Controllers.CartController;
import Controllers.OrderController;
import Controllers.ProductsController;
import Core.SharedPrefs;
import Models.Customer;
import Models.Order;
import Models.OrderLevel;
import Models.PaymentMode;
import Models.Product;
import Models.Cart;
import Utils.Input;
import Utils.Output;

public class CustomerCartPage {
    private static CustomerCartPage instance;

    private CustomerCartPage() {}

    public static CustomerCartPage getInstance() {
        if(instance == null) {
            instance = new CustomerCartPage();
        }
        return instance;
    }

    public void showAllProducts() {
        Customer customer = SharedPrefs.getPrefs().getUser();
        ArrayList<Cart> filteredData = CartController.getInstance().getProductsInCart(customer.getId());
        if(filteredData.isEmpty()) {
            Output.showErrorOutput("The Cart is empty");
            return;
        }
        double total = 0;
        for(Cart cart: filteredData) {
            Product product = ProductsController.getInstance().getProduct(cart.getProductId());
            Output.showOutput("x"+cart.getCount()+" - "+product.toStringCustomer());
            double finalPrice = product.getPrice() - (product.getPrice() * (product.getDiscount() / 100));
            total += cart.getCount() * finalPrice;
        }
        Output.showSuccessOutput("Total: "+total+" $");
    }

    public void deleteProduct() {
        Customer customer = SharedPrefs.getPrefs().getUser();
        ArrayList<Cart> filteredData = CartController.getInstance().getProductsInCart(customer.getId());
        if(filteredData.isEmpty()) {
            Output.showErrorOutput("The Cart is empty");
            return;
        }
        int index = 0;
        int choice = 0;
        for(Cart cart: filteredData) {
            Product product = ProductsController.getInstance().getProduct(cart.getProductId());
            Output.showOutput(index+" - "+product.toStringCustomer()+" x"+cart.getCount());
            index++;
        }
        while (true) {
            choice = Input.getInt("Enter the Index of the product to modify: ");
            if(choice >= 0 && choice < index) {
                break;
            } else {
                Output.showWarningOutput("Incorrect Input! Try Again");
            }
        }
        Cart cart = filteredData.get(choice);
        Product product = ProductsController.getInstance().getProduct(cart.getProductId());
        int remain = 0;
        int countInCart = 0;
        while(true) {
            int count = Input.getInt("Enter 0 to completely remove or the count to remove the product upto: ");
            if(count == 0) {
                CartController.getInstance().removeCartEntry(cart);
                remain = product.getStock() + cart.getCount();
                break;
            } else if(count > cart.getCount()) {
                Output.showWarningOutput("You entered the value beyond you kept try again!");
            } else if(count < 0) {
                Output.showWarningOutput("Incorrect Input Try Again!");
            } else {
                remain = product.getStock() + count;
                countInCart = cart.getCount() - count;
                if(countInCart == 0) {
                    CartController.getInstance().removeCartEntry(cart);
                } else {
                    cart.setCount(countInCart);
                    CartController.getInstance().updateCartEntry(cart);
                }
                break;
            }
        }
        product.setStock(remain);
        ProductsController.getInstance().updateProduct(product);
        Output.showSuccessOutput("The Cart have been successfully modified");
    }

    public void moveCartToOrder() {
        Customer customer = SharedPrefs.getPrefs().getUser();
        ArrayList<Cart> filteredData = CartController.getInstance().getProductsInCart(customer.getId());
        if(filteredData.isEmpty()) {
            Output.showErrorOutput("The Cart is empty");
            return;
        }        
        String address = Input.getString("Enter the address for the order: ");
        PaymentMode paymentMode = PaymentMode.values()[Input.getEnumInput(PaymentMode.values())];
        Product product;
        Order newOrder;
        for(Cart cart: filteredData) {
            product = ProductsController.getInstance().getProduct(cart.getProductId());
            newOrder = new Order();
            newOrder.setCount(cart.getCount());
            newOrder.setProductId(cart.getProductId());
            newOrder.setCustomerId(customer.getId());
            newOrder.setMerchantId(product.getMerchId());
            newOrder.setPaymentMode(paymentMode);
            newOrder.setOrderLevel(OrderLevel.values()[1]);
            newOrder.setAddress(address);
            double itemSubTotal = cart.getCount() * product.getFinalPrice();
            newOrder.setItemSubtotal(itemSubTotal);
            double grandTotal = itemSubTotal + (itemSubTotal > 500 ? 0 : 40) + 5;
            newOrder.setGrandTotal(grandTotal);
            OrderController.getInstance().saveOrder(newOrder);
            CartController.getInstance().removeCartEntry(cart);
        }
        Output.showSuccessOutput("The Orders have been successfully placed, Now you can check your orders in Orders Page");
    }

    public void showCartPage() {
        Output.showOutput("Welcome to Cart Management Page");
        while(true) {
            int choice = Input.getInputMenu(
                "Products in Cart",
                "Remove Products in Cart",
                "Move Cart To Order"
            );
            if(choice == 0) {
                return;
            }
            switch(choice) {
                case 1 -> showAllProducts();
                case 2 -> deleteProduct();
                case 3 -> moveCartToOrder();
            }
        }
    }
}
