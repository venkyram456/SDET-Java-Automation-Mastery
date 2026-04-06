package innerclasses;

public class InnerConcept15 {

	public static void main(String[] args) {
		// inner static alss
		mann vn = new InnerConcept15.mann();
		vn.test();

	}
	
	public static class mann{
		public void test() {
			int i =10;
			System.out.println(i+30);
		}
	}

}
