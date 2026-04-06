package comparableandcomparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Assignment1 {

	public static void main(String[] args) {
		Book book[] = {
//			new Book("Harrypoter","Steve",545),
//			new Book("java","james gasling",435),
//			new Book("bhagavathgitha","Ganesha",234)
			};
		
		List<Book> list = new ArrayList<>(Arrays.asList(book));
		Collections.sort(list);
		System.out.println(list);
	}
}

class Book implements Comparable<Book>{
	String bookTitle;
	String author;
	int isbn;
	
	public Book(String bookTitle,String author,int isbn) {
		this.bookTitle = bookTitle;
		this.author = author;
		this.isbn = isbn;
	}
	
	public String toString() {
		return bookTitle + " " + author + " " + isbn;
	}
	


	public int compareTo(Book anotherBook) {
		
		return Integer.compare(this.isbn, anotherBook.isbn);
	}
	
	
	
}
