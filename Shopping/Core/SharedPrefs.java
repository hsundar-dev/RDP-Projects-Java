package Core;
import Models.*;
import Utils.Output;

public class SharedPrefs {
    public static SharedPrefs prefs;

    private SharedPrefs() {}

    public static SharedPrefs getPrefs() {
        if(prefs == null) {
            prefs = new SharedPrefs();
        }
        return prefs;
    }

    private boolean isAuthenticated;
    private User user;

    public void setIsAuthenticated(boolean isAuthenticated) {
        this.isAuthenticated = isAuthenticated;
    }
    public boolean checkAuthenticated() {
        return this.isAuthenticated;
    }

    @SuppressWarnings("unchecked")
    public <T extends User> T getUser() {
        return (T) user;
    }
    public void setUser(User user) {
        Output.showOutput("User Set to: "+user.getName());
        this.user = user;
    }
}
