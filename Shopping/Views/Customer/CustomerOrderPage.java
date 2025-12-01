package Views.Customer;
import java.util.ArrayList;
import Controllers.OrderController;
import Controllers.ProductsController;
import Controllers.UserController;
import Core.SharedPrefs;
import Models.*;
import Utils.Colors;
import Utils.Input;
import Utils.Output;

public class CustomerOrderPage {
    private static CustomerOrderPage instance;

    private CustomerOrderPage() {}

    public static CustomerOrderPage getInstance() {
        if(instance == null) {
            instance = new CustomerOrderPage();
        }
        return instance;
    }

    public void showSingleOrder(Order order) {
        Product product = ProductsController.getInstance().getProduct(order.getProductId());
        Merchant merchant = UserController.getInstance().getMerchant(product.getMerchId());
        Output.showOutput("");
        Output.showOutput("Order Placed: "+order.getDateOfOrderString());
        Output.showOutput("Order Level: "+order.getOrderLevel().getValue());
        Output.showOutput("Product Name: "+product.getTitle());
        Output.showOutput("Sold By: "+merchant.getShop().getName());
        Output.showOutput("Payment Mode: "+order.getPaymentMode().getValue());
        Output.showOutput("Deliver To: "+order.getAddress());
        Output.showOutput(Colors.BOLD+"Order Summary"+Colors.RESET);
        Output.showOutput("  Item(s) subtotal: "+order.getItemSubtotal()+" ₹");
        Output.showOutput("  Item(s) Count: "+order.getCount()+" Pieces");
        Output.showOutput("  shipping:  ₹"+40);
        Output.showOutput("  Marketplace Fee:  ₹"+5);
        Output.showOutput("  Total:  ₹"+(order.getGrandTotal() + (order.getItemSubtotal() > 500 ? 40: 0)));
        Output.showOutput("  Promotion Applied:  ₹"+(order.getItemSubtotal() > 500 ? "-40": 0));
        Output.showSuccessOutput("  Grand Total:  ₹"+order.getGrandTotal());
    }

    public void showSingleLineOrder(Order order, int index) {
        Product product = ProductsController.getInstance().getProduct(order.getProductId());
        Merchant merchant = UserController.getInstance().getMerchant(product.getMerchId());
        Output.showOutput(index+" - "+product.getTitle()+" Sold by: "+merchant.getShop().getName());
        Output.showOutput("Ordered Placed On: "+order.getDateOfOrderString());
    }

    public Order getSingleOrder() {
        Customer customer = SharedPrefs.getPrefs().getUser();
        ArrayList<Order> data = OrderController.getInstance().getOrdersForCustomer(customer.getId());
        if(data.isEmpty()) {
            Output.showErrorOutput("There are no orders yet");
            return null;
        }
        int index = 0;
        int choice = 0;
        for(Order order: data) {
            showSingleLineOrder(order, index);
            index++;
        }
        while(true) {
            choice = Input.getInt("Enter -1 to Exit Or Enter the Index of the Order to get it: ");
            if(choice == -1) {
                return null;
            } else if(choice >= 0 && choice < index) {
                return data.get(choice);
            } else {
                Output.showErrorOutput("Incorrect Input! Try Again");
            }
        }
    }

    public void showAllOrder() {
        Order order = getSingleOrder();
        if(order == null) {
            return;
        }
        showSingleOrder(order);
    }

    public void cancelOrder() {
        Order order = getSingleOrder();
        if(order == null) {
            return;
        }
        int count = order.getCount();
        int productId = order.getProductId();
        Product product = ProductsController.getInstance().getProduct(productId);
        count = product.getStock() + count;
        product.setStock(count);
        ProductsController.getInstance().updateProduct(product);
        OrderController.getInstance().cancelOrder(order);
        Output.showOutput("");
        Output.showSuccessOutput("Your Order Cancellation is Initiated");
        Output.showInfoOutput("Your Money Will Be Refunded To You Within 2 - 3 Days");
    }

    public void showTrackingInfo(Order order) {
        OrderLevel orderLevel = order.getOrderLevel();
        OrderLevel[] values = OrderLevel.values();
        for(OrderLevel level: values) {
            if(level.ordinal() == 0) {
                if(level.ordinal() == orderLevel.ordinal()) {
                    Output.showOutput(" ◉ "+level.getValue());
                    break;
                }
                continue;
            } else if(level.ordinal() == orderLevel.ordinal()) {
                Output.showOutput(" ◉ "+level.getValue());
                break;
            } else {
                Output.showOutput(" ● "+level.getValue());
            }
            Output.showOutput(" │\n ↓");
        }
    }

    public void trackOrder() {
        Order order = getSingleOrder();
        if(order == null) {
            return;
        }
        showTrackingInfo(order);
    }

    public void showOrderPage() {
        Output.showOutput("Welcome to Orders Main Page!");
        while(true) {
            int choice = Input.getInputMenu(
                "Show Orders",
                "Cancel Orders",
                "Track Orders"
            );
            if(choice == 0) {
                return;
            }
            switch(choice) {
                case 1 -> showAllOrder();
                case 2 -> cancelOrder();
                case 3 -> trackOrder();
            }
        }
    }
}