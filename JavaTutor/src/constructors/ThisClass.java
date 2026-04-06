package constructors;

public class ThisClass {
	String brand;
	int price;

	public static void main(String[] args) {
		ThisClass m1 = new ThisClass("Sumsung",50000);
		ThisClass m2 = new ThisClass();
		m1.display();
		m2.display();
}

	public ThisClass(String brand, int price) {
		this.brand = brand;
		this.price = price;
		//model = "motorola";
		//cost = 5000;


	}
	
	//public ThisClass(int)

	public ThisClass() {
		this("Apple", 50067);
	}

	public void display() {
		System.out.println("Brand:"+brand+",Price"+price);
	}

}
