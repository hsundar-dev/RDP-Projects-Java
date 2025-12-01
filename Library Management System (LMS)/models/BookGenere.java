package models;

public enum BookGenere {
	SCIFI(1),
	ROMANTIC(2),
	HORROR(3),
	HUMOUR(4),
	PHILOSOPHY(5);
	
	private int sectionId;
	
	BookGenere(int id) {
		this.sectionId = id;
	}
	
	public int getSectionId() {
		return this.sectionId;
	}
}