package comparableandcomparator;

import java.util.*;


public class Assignment2 {

	public static void main(String[] args) {
		Product prod[] = {
				new Product(" Rice ",20,2," Food "),
				new Product(" TV ",50500.00,1," Electronics "),
				new Product(" Shoe ",4500,4," Fashion "),
				new Product(" iceacream ",20,5," Food "),
				new Product(" paper ",20,8,null)
				

		};

		Comparator<Product> category = Comparator.comparing(c->c.category,Comparator.nullsFirst(Comparator.naturalOrder()));
		Comparator<Product> price = Comparator.comparing(p->p.price);
		Comparator<Product> quantity = Comparator.comparing(q->q.stockQuantity);

		List<Product> products = new ArrayList<>(Arrays.asList(prod));
		Collections.sort(products,category.thenComparing(price.reversed()).thenComparing(quantity));
		System.out.println(products);
	}

}

class Product{
	String name;
	double price;
	int stockQuantity;
	String category;

	public Product(String name,double price,int stockQuantity,String category) {
		this.name = name;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.category = category;
	}

	public String toString() {
		return name + ""+ price +""+stockQuantity+""+category;
	}

}
