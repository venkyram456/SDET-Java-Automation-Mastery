package comparableandcomparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AuthorLengthComparator {

	public static void main(String[] args) {
		Comparator<Book> len = Comparator.comparing(t->t.author,Comparator.nullsLast(Comparator.naturalOrder()));
		Comparator<Book> title = Comparator.comparing(t -> t.bookTitle);
		Comparator<Book> isbn = Comparator.comparing(I -> I.isbn);
		Book com[] = {
				new Book("Java","Steve",435),
				new Book("Harrypoter","Steve",545),
				new Book("Bhagavathgitha","Ganesha",234),
				new Book("RichDadypoordady",null,234)
				
				};
		List<Book> length = new  ArrayList<>(Arrays.asList(com));
		Collections.sort(length,len);
		System.out.println(length);
		
		Collections.sort(length,isbn.reversed());
		System.out.println(length);

	}

}
