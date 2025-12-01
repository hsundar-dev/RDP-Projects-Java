package Models;

public class Admin extends User {
    private int id;

    private static int idGen = 0;

    public Admin() {
        this.id = idGen++;
    }

    public int getId() {
        return id;
    }
}
