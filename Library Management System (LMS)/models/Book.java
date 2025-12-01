package models;

public record Book(
	int id,
	String isbn,
	String title,
	int authorId,
	int publisherId,
	BookGenere genere,
	int price
) {
	private static int idGen = 0;
	
	public Book(String isbn, String title, int authorId, int publisherId, BookGenere genere, int price) {
        this(idGen++, isbn, title, authorId, publisherId, genere, price);
    }
}