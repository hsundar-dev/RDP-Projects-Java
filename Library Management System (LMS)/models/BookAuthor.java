package models;

public record BookAuthor(
	int id,
	String name
) {
	private static int idGen = 0;
	
	public BookAuthor(String name) {
        this(idGen++, name);
    }
}