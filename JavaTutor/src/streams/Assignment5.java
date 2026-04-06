package streams;

import java.util.Arrays;
import java.util.List;

public class Assignment5 {

	public static void main(String[] args) {
		/*You are given a list of employees, where each employee has a name and a salary.
		Your task is to go through the list and apply the following rules based on their salary to calculate a bonus:

		If the salary is up to ₹30,000, apply a 15% bonus.
		If the salary is more than ₹30,000 and up to ₹75,000, apply a 12.5% bonus.
		If the salary is above ₹75,000, apply a 10% bonus.

		After calculating the bonus-adjusted salaries, you should display the names and updated salaries (original + bonus) of all
		employees who originally earned more than ₹50,000. Finally, print the total number of such employees who earned above
		₹50,000 before the bonus.*/
		
		List<Employee> employees = Arrays.asList(
				new Employee("Arjun",28000),
				new Employee("Meera",52000),
				new Employee("Rahul",61000),
				new Employee("Divya",47000),
				new Employee("Karan",75000),
				new Employee("Neha",82000)
				
				);
		   long count = employees.stream().filter(e->e.getSalary()>50000)
			 .map(e->{
		         double bonus = 0;
		          if(e.getSalary()<=75000) {
		        	 bonus = e.getSalary()*.125;
		        	}
		         else {
		        	 bonus = e.getSalary()*.10;
		         }
		         
		         e.setSalary(e.getSalary()+bonus);
		         return e;
				
		}).peek(e->System.out.println(e.getName()+" update salary "+ e.getSalary())).count();
			 
			 System.out.println(count);
	}
		}

class Employee{
	String name;
	double salary;
	
	public Employee(String name,int salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public String getName() {
		return name;
	}
	
	public double getSalary() {
		return salary;
	}
}
