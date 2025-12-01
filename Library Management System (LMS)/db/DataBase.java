package db;
import java.util.*;
import models.*;

final class DataBase {
	Map<Integer, Book> bookData;
	Map<Integer, BookAuthor> bookAuthorData;
	Map<Integer, BookPublisher> bookPublisherData;
	
	Map<String, User> userData;
	Map<Integer, Library> libData;
}