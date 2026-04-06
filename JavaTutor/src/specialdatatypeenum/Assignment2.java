package specialdatatypeenum;

public class Assignment2 {

	public static void main(String[] args) {
		enum CoffeeSize{
			SMALL(2.50),MEDIUM(3.25),LARGE(4.00);
			final double price;
			
			
			private CoffeeSize(double price) {
				this.price = price;
			}
			
			public void getDescription() {
				System.out.printf("This is a [SIZE] = %s coffee and it costs $[PRICE]= %.1f",this.name(),this.price);
			}
			
			
		}
		
		CoffeeSize size = CoffeeSize.SMALL;
		size.getDescription();
		
		
		
		
		

	}

}
