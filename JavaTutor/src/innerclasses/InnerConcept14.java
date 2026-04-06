package innerclasses;

public class InnerConcept14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public class inner implements InnerInterface{

		@Override
		public void testing() {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void grouping() {
			// TODO Auto-generated method stub
			
		}
		
	}
	
	public class extra extends inner{
		public void tt() {
			testing();
		}
	}

}
