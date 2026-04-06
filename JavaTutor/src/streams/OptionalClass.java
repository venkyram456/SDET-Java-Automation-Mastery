package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

public class OptionalClass {

	public static void main(String[] args) {
		
		ArrayList<Student> students = new ArrayList<>(Arrays.asList(
				new Student(101,null,"Bangalore"),
				new Student(102,"suresh","vizag"),
				new Student(103,"Ramesh",null),
				new Student(104,"arun",null)
				
				
				));
		
		Student student = students.get(1);
		int id = student.getId();
		System.out.println(id);
		Optional<String> name = student.getName();
		name.ifPresentOrElse(s->System.out.println(name.get().length()), ()->System.out.println("NA"));
		Optional<String> adress = student.getAddress();
		adress.ifPresentOrElse(a->System.out.println(adress.get().length()), ()->System.out.println("NA"));
		}
}

class Student{
	int id;
	String name;
	String address;
	public Student(int id, String name, String address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public Optional<String> getName() {
		return Optional.ofNullable(name);
	}
	public Optional<String> getAddress() {
		return Optional.ofNullable(address);
	}
	
}
