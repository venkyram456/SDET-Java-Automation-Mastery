package thiskeyword;

public class MethodChaining {
      String name = "venky";
      int age = 32;
      
	

	public String getName() {
		return name;
	}



	  public MethodChaining setName(String name) {
		  this.name = name;
		  return this;
	  }



	  public int getAge() {
		  return age;
	  }



	  public MethodChaining setAge(int age) {
		  this.age = age;
		  return this;
	  }



	public static void main(String[] args) {
		MethodChaining e1 = new MethodChaining();
		e1.setName("batman").setAge(32);

	}

}
