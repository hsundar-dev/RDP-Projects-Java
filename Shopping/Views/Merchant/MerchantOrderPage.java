package Views.Merchant;
import java.util.ArrayList;
import Controllers.OrderController;
import Controllers.ProductsController;
import Controllers.UserController;
import Core.SharedPrefs;
import Models.*;
import Utils.Colors;
import Utils.Input;
import Utils.Output;

public class MerchantOrderPage {
    private static MerchantOrderPage instance;

    private MerchantOrderPage() {}

    public static MerchantOrderPage getInstance() {
        if(instance == null) {
            instance = new MerchantOrderPage();
        }
        return instance;
    }

    public void showSingleOrder(Order order) {
        Product product = ProductsController.getInstance().getProduct(order.getProductId());
        Customer customer = UserController.getInstance().getCustomer(order.getCustomerId());
        Output.showOutput("");
        StringBuilder builder = new StringBuilder();
        builder.append(customer.getName());
        builder.append(" has Submitted an Order requesition on ");
        builder.append(order.getDateOfOrderString());
        builder.append(" for ");
        builder.append(product.getTitle());
        builder.append(". Order Details are below");
        Output.showOutput(builder.toString());
        Output.showOutput(" ");
        Output.showOutput(Colors.BOLD+"Order Summary"+Colors.RESET);
        Output.showOutput("Order Id: "+order.getId());
        Output.showOutput("Product Name: "+product.getTitle());
        Output.showOutput("Placed By: "+customer.getName());
        Output.showOutput("Deliver To: "+order.getAddress());
        Output.showOutput("Price Paid:  ₹"+order.getGrandTotal());
        Output.showOutput("Payment Mode: "+order.getPaymentMode().getValue());
        if(order.getPaymentMode().ordinal() == 0 && !order.getIsPaymentDone()) {
            Output.showOutput("Payment Status: "+Colors.YELLOW+"Not Done Yet"+Colors.RESET);
        } else if(order.getIsPaymentDone()) {
            Output.showOutput("Payment Status: "+Colors.GREEN+"Done"+Colors.RESET);
        } else {
            Output.showOutput("Payment Status: "+Colors.RED+"Not Done"+Colors.RESET);
        }
    }

    public void showSingleLineOrder(Order order, int index) {
        Product product = ProductsController.getInstance().getProduct(order.getProductId());
        Customer customer = UserController.getInstance().getCustomer(order.getCustomerId());
        Output.showOutput(index+" - "+product.getTitle()+" Placed by: "+customer.getName());
        Output.showOutput("Ordered Placed On: "+order.getDateOfOrderString());
    }

    public Order getSingleOrder() {
        Merchant merchant = SharedPrefs.getPrefs().getUser();
        ArrayList<Order> data = OrderController.getInstance().getOrdersForMerchant(merchant.getId());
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

    public void rejectOrder() {
        Order order = getSingleOrder();
        if(order == null) {
            return;
        }
        Output.showSuccessOutput("Current Level: "+order.getOrderLevel().getValue());
        order.setOrderLevel(OrderLevel.values()[0]);
        Output.showSuccessOutput("The Order is rejected and will be notified to customer soon");
        Output.showInfoOutput("However if you want to reopen the order you can do so in update tracking page");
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

    public void updateTracking() {
        Order order = getSingleOrder();
        if(order == null) {
            return;
        }
        Output.showSuccessOutput("Current Level: "+order.getOrderLevel().getValue());
        int level = Input.getEnumInput(OrderLevel.values());
        order.setOrderLevel(OrderLevel.values()[level]);
        Output.showSuccessOutput("The tracking info updated successfully");
    }

    public void showOrderPage() {
        Output.showOutput("Welcome to Orders Main Page!");
        while(true) {
            int choice = Input.getInputMenu(
                "Show Orders",
                "Reject Order",
                "Update Tracking",
                "Track Order"
            );
            if(choice == 0) {
                return;
            }
            switch(choice) {
                case 1 -> showAllOrder();
                case 2 -> rejectOrder();
                case 3 -> updateTracking(); 
                case 4 -> trackOrder();
            }
        }
    }
}