package Models;

public class Customer extends User {
    private int id;

    private static int idGen = 0;

    public Customer() {
        this.id = idGen++;
    }

    public int getId() {
        return id;
    }
}
