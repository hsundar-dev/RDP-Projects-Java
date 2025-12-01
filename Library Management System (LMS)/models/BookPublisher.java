package models;

public record BookPublisher(
	int id,
	String name
) {
	private static int idGen = 0;
	
	public BookPublisher(String name) {
        this(idGen++, name);
    }
}