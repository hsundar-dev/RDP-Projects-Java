package utilities;

public class User {
	private int id;
	private static int count = 0;
	private String name;
	private long phoneNum;
	private String userName;
	private String password;
	
	public User() {}
	
	public void setId() {
		this.id = count++;
	}
	public int getId() {
		return this.id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return this.name;
	}
	
	public void setPhoneNum(long phoneNum) {
		this.phoneNum = phoneNum;
	}
	public long getPhoneNum() {
		return this.phoneNum;
	}
	
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserName() {
		return this.userName;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPassword() {
		return this.password;
	}
}