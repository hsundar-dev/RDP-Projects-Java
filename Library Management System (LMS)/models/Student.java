package models;

public class Student extends User {
	private static int collegeIdGen = 0;
	
	public Student() {
		this.collegeId = "STU"+collegeIdGen++;
	}
}