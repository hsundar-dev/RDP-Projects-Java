package models;

public class User {
	private int id;
	private static int idGen = 0;
	private String name;
	private String phoneNum;
	protected String collegeId;

	public void setId() {
		this.id = idGen++;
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
	
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}
	public String getPhoneNum() {
		return this.phoneNum;
	}

	public String getCollegeId() {
		return this.collegeId;
	}

	public String toString() {
		return this.collegeId+" . "+this.name+" . "+this.phoneNum;
	}
}