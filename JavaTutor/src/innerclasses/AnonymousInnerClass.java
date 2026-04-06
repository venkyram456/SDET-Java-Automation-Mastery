package innerclasses;

public class AnonymousInnerClass {

	public static void main(String[] args) {
		
//		InnerAbstractClass code = new InnerAbstractClass() {
//
//			@Override
//			public void seperated() {
//				System.out.println("seperated");
//				
//			}
//			public void group() {
//				System.out.println("Updated group");
//			}
//			
//		};
//		code.group();
//		code.seperated();
		
		InnerInterface in = new InnerInterface() {

			@Override
			public void testing() {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void grouping() {
				System.out.println("coded");
				
			}
			
			
		};in.grouping();
		

	}

}

 