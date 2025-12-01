package Views.Admin;
import Models.Order;
import Models.Product;
import Utils.Input;
import Utils.Output;

import java.util.ArrayList;

import Controllers.OrderController;
import Controllers.ProductsController;
import Controllers.UserController;
import Models.Customer;
import Models.Merchant;

public class AdminOrdersPage {
    private static AdminOrdersPage instance;

    private AdminOrdersPage() {}

    public static AdminOrdersPage getInstance() {
        if(instance == null) {
            instance = new AdminOrdersPage();
        }
        return instance;
    }

    public void showSingleOrder(Order order) {
        Merchant merchant = UserController.getInstance().getMerchant(order.getMerchantId());
        Product product = ProductsController.getInstance().getProduct(order.getProductId());
        Customer customer = UserController.getInstance().getCustomer(order.getCustomerId());
        String space = " ";
        Output.showOutput("Transactions Details");
        Output.showOutputF("%3s Date of Order: %s", space, order.getDateOfOrderString());
        Output.showOutputF("\n%3s Order Level: %s", space, order.getOrderLevel().getValue());
        Output.showOutputF("\n%3s Merchant Name: %s", space, merchant.getName());
        Output.showOutputF("\n%3s Merchant Shop Name: %s", space, merchant.getShop().getName());
        Output.showOutputF("\n%3s Product Title: %s", space, product.getTitle());
        Output.showOutputF("\n%3s Order Summary:", space);
        Output.showOutputF("\n%6s Price Per Piece: %.2f", space, product.getFinalPrice());
        Output.showOutputF("\n%6s No of Piece: %d", space, order.getCount());
        Output.showOutputF("\n%6s Total Price: %.2f", space, order.getGrandTotal());
        Output.showOutputF("\n%3s Customer Name: %s", space, customer.getName());
        Output.showOutputF("\n%3s Customer Delivery Address: %s\n", space, order.getAddress());
    }

    public void showSingleLineOrder(Order order, int index) {
        Merchant merchant = UserController.getInstance().getMerchant(order.getMerchantId());
        Product product = ProductsController.getInstance().getProduct(order.getProductId());
        Customer customer = UserController.getInstance().getCustomer(order.getCustomerId());

        Output.showOutputF("\n%d - %5s --> %5s --> %5s ( %s )\n", index, merchant.getName(), product.getTitle(), customer.getName(), order.getDateOfOrderString());
    }

    public void showOrderDetail() {
        ArrayList<Order> orders = OrderController.getInstance().getOrdersForAdmin();
        if(orders.isEmpty()) {
            Output.showErrorOutput("There are no orders");
            return;
        }
        int index = 0;
        int choice = 0;
        for(Order order: orders) {
            showSingleLineOrder(order, index);
            index++;
        }
        while(true) {
            choice = Input.getInt("Enter -1 to Exit Or Enter the index of the order to get detailed view: ");
            if(choice == -1) {
                return;
            } else if(choice >= 0 && choice < index) {
                showSingleOrder(orders.get(choice));
                break;
            } else {
                Output.showErrorOutput("Incorrect Input Try Again!");
            }
        }
    }
}
