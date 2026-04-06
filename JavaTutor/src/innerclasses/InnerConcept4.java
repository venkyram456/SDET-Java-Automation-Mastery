package innerclasses;

public class InnerConcept4 {

	public static void main(String[] args) {
		/* Can we have main method in all the classes present at
		root level of java file?
		Answer: yes we  can have but any one main method class can run at once
		*/
		
		
System.out.println("main");
	}

}

  class hm{
	  public static void main(String[] args) {
		System.out.println("first");
	}
	  
  }
  
  class ym{
	  public static void main(String[] args) {
		System.out.println("second");
	}
	  
  }
