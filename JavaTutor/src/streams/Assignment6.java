package streams;

import java.util.Arrays;
import java.util.List;

public class Assignment6 {

	public static void main(String[] args) {
		
		List<Product> prod = Arrays.asList(
				new Product("Pen",5.0),
				new Product("Notebook",15.0),
				new Product("Eraser",2.0),
				new Product("Calculator",50.0)
				
				);
		
		prod.stream().
		filter(p->p.price>10.0)
		.map(n->{
			double priceIncreas = 0;
			priceIncreas = n.getPrice()*0.5;
			n.setPrice(n.getPrice()+priceIncreas);
			return n;
		}).forEach(e->System.out.println(e.name+"  upated price "+e.getPrice()));
		
			
		
		
	

	}

}

class Product{
	String name;
	double price;
	
	public Product(String name,double price) {
		this.name = name;
		this.price = price;
	}
	
	public String getName() {
		return name;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public double getPrice() {
		return price;
	}
}
