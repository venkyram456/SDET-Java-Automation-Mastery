package comparableandcomparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TitleComparator {

	public static void main(String[] args) {
		
		Comparator<Book> bok = Comparator.comparing(s->s.bookTitle);
				
				 
                    Book com[] = {
					new Book("Harrypoter","Steve",545),
					new Book("Java","Jamesgasling",435),
					new Book("Bhagavathgitha","Ganesha",234)
					};
			
			List<Book> list = new  ArrayList<>(Arrays.asList(com));
			Collections.sort(list,bok);
			System.out.println(list);
			
		};

	}






