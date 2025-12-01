package Controllers;
import java.util.ArrayList;
import java.util.HashMap;
import Core.DB;
import Models.Order;
import Models.OrderLevel;

public class OrderController { 
    private static OrderController instance;

    private OrderController() {}

    public static OrderController getInstance() {
        if(instance == null) {
            instance = new OrderController();
        }
        return instance;
    }

    public HashMap<Integer, Order> getAllOrders() {
        return DB.getInstance().orders;
    }

    public Order getOrder(int orderId) {
        return DB.getInstance().orders.get(orderId);
    }

    public void saveOrder(Order order) {
        DB.getInstance().orders.put(order.getId(), order);
    }

    public void cancelOrder(Order order) {
        DB.getInstance().orders.remove(order.getId());
    }

    public void updateOrder(Order order) {
        DB.getInstance().orders.replace(order.getId(), order);
    }

     public ArrayList<Order> getOrdersForAdmin() {
        ArrayList<Order> filteredData = new ArrayList<>();
        HashMap<Integer, Order> data = DB.getInstance().orders;
        for(Order order: data.values()) {
            filteredData.add(order);
        }
        return filteredData;
    }

    public ArrayList<Order> getOrdersForCustomer(int customerId) {
        ArrayList<Order> filteredData = new ArrayList<>();
        HashMap<Integer, Order> data = DB.getInstance().orders;
        for(Order order: data.values()) {
            if(order.getCustomerId() == customerId) {
                filteredData.add(order);
            }
        }
        return filteredData;
    }

    public ArrayList<Order> getOrdersForMerchant(int merchantId) {
        ArrayList<Order> filteredData = new ArrayList<>();
        HashMap<Integer, Order> data = DB.getInstance().orders;
        for(Order order: data.values()) {
            if(order.getMerchantId() == merchantId) {
                filteredData.add(order);
            }
        }
        return filteredData;
    }

    public ArrayList<Order> getOrdersForMerchant(int merchantId, OrderLevel orderLevel) {
        ArrayList<Order> filteredData = new ArrayList<>();
        HashMap<Integer, Order> data = DB.getInstance().orders;
        for(Order order: data.values()) {
            if(order.getMerchantId() == merchantId && order.getOrderLevel().ordinal() == orderLevel.ordinal()) {
                filteredData.add(order);
            }
        }
        return filteredData;
    }
}
