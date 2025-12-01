package Models;

public class User {
    private String name;
    private String phoneNum;
    private String email;
    private String username;
    private String password;

    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }
    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getEmail() {
        return this.email;        
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserName() {
        return this.username;
    }
    public void setUserName(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean checkUsername(String username) {
        return username.equals(this.username);
    }

    public boolean authorize(String username, String password) {
        if(username.equals(this.username) && password.equals(this.password)) {
            return true;
        } else {
            return false;
        }
    }
}
