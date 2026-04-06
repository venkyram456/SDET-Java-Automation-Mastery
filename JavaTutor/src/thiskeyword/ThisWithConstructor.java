package thiskeyword;

public class ThisWithConstructor {
	
	String name;
	String skills;
	int salary;

	public static void main(String[] args) {
		ThisWithConstructor student = new ThisWithConstructor("venky","java",55055);
		ThisWithConstructor student1 = new ThisWithConstructor();
		student.display();
		student1.display();
		
		

	}
	
	public ThisWithConstructor() {
		this("dafaultname","defaultskill",4000);
	}
	
	public ThisWithConstructor(String name,String skills,int salary) {
		this.name = name;
		this.skills = skills;
		this.salary = salary;
	}
	
	public void display() {
		System.out.println(name+"\n"+skills+"\n"+salary);
	}

}
