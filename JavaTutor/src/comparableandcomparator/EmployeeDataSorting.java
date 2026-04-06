package comparableandcomparator;

import java.util.Arrays;
import java.util.*;

public class EmployeeDataSorting {

	public static void main(String[] args) {
		Integer ar [] = {3,2,5,1,6,8};
		Arrays.sort(ar);
		//System.out.println(Arrays.toString(ar));
		
//		List<Integer> list = new ArrayList<>(Arrays.asList(ar));
//		Collections.sort(list);
		//System.out.println(list);
		
		Employee employee[] = {
				new Employee(101, "Venky" ,50500),
				new Employee(105, "Sita" ,65000),
				new Employee(103, "Govinda" ,70500),
				new Employee(102, "Hanuman" ,95000),
				new Employee(104, "Rama" ,70000),
				};
		
		Arrays.sort(employee);
		System.out.println(Arrays.toString(employee));
		
		List<Employee> list = new ArrayList<>(Arrays.asList(employee));
		Collections.sort(list);
		System.out.println(list);
		}
}

class Employee implements Comparable<Employee>{
	int emId;
	String name;
	int salary;
	public Employee(int emId, String name, int salary) {
		this.emId = emId;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		
		return emId + " " + name + " " + salary;
	}
	@Override
	public int compareTo(Employee anotherEmployee) {
return Integer.compare(anotherEmployee.emId,this.emId );
		//return this.name.compareTo(anotherEmployee.name);
	}
	
}
