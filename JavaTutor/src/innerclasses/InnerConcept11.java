package innerclasses;

public class InnerConcept11 {
	
static int j = 20;
     int i = 10;
	public static void main(String[] args) {
		InnerConcept11 vn = new InnerConcept11();
		//System.out.println(vn.i);
		inn nd = vn.new inn();
		nd.add();
		//nd.fn();
		//meth wwe = vn.new meth();
		//wwe.add();
	}
	
	public class inn{
		private int i =45;
		public void add() {
			int i =40;
			int j = 30;
			System.out.println(InnerConcept11.this.i);
		}
		
		public  void fn() {
			//System.out.println(j);
		}
		
		
		
	}
	
	public class meth{
		public void add() {
			inn dd = new inn();
			dd.fn();
		}
	}

}
