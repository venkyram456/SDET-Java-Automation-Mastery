package Interviewprograms;

import java.util.ArrayList;
import java.util.HashMap;

public class ListOfEmployeeDetails {

	public static void main(String[] args) {
		
		ArrayList<Employee> list = new ArrayList<>();
		list.add(new Employee("venky",234,50550.55,"India"));
		list.add(new Employee("venky",234,50550.55,"India"));
		list.add(new Employee("venky",234,50550.55,"India"));
		list.add(new Employee("venky",234,50550.55,"India"));
		list.add(new Employee("venky",234,50550.55,"India"));
		
		System.out.println(list);
		
	}

}

class Employee{
	String employeeName;
	int id;
	double salary;
	String country;
	
	public Employee(String employeeName,int id,double salary,String country) {
		 this.employeeName = employeeName;
		 this.id  = id;             
	   this.salary = salary;  
	   this.country = country;
	   
	   
}

	@Override
	public String toString() {
		return employeeName + " " + id + " " + salary + " "+ country;
	} 
}
