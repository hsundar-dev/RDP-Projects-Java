package Controllers;
import java.util.ArrayList;
import java.util.HashMap;
import Core.DB;
import Models.Cart;

public class CartController {
    private static CartController instance;

    private CartController() {}

    public static CartController getInstance() {
        if(instance == null) {
            instance = new CartController();
        }
        return instance;
    }

    public HashMap<Integer, Cart> getAllCartEntry() {
        return DB.getInstance().carts;
    }

    public Cart getCart(int cartId) {
        return DB.getInstance().carts.get(cartId);
    }

    public void addCartEntry(Cart cart) {
        DB.getInstance().carts.put(cart.getId(), cart);
    }

    public void updateCartEntry(Cart cart) {
        DB.getInstance().carts.replace(cart.getId(), cart);
    }

    public void removeCartEntry(Cart cart) {
        DB.getInstance().carts.remove(cart.getId());
    }

    public ArrayList<Cart> getProductsInCart(int customerId) {
        ArrayList<Cart> filteredArray = new ArrayList<>();
        HashMap<Integer, Cart> data = DB.getInstance().carts;
        for(Cart cart: data.values()) {
            if(customerId == cart.getCustomerId()) {
                filteredArray.add(cart);
            }
        }
        return filteredArray;
    }
}
