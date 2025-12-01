package models;

public class Staff extends User {
	private static int collegeIdGen = 0;
	
	public Staff() {
		collegeId = "STF"+collegeIdGen++;
	}
}