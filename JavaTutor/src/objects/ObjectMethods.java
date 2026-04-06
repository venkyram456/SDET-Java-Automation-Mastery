package objects;

import java.util.Objects;

public class ObjectMethods {

	
		public static void main(String[] args) {
	        Student s1 = new Student(101, "Arjun");
	        Student s2 = new Student(101, "Arjun");
	        String s = new String("venky");
            String v = new String("venky");
	        System.out.println(s==v);
	        System.out.println(s1); // toString() కాల్ అవుతుంది
	        System.out.println("S1 and S2 are equal: " + s1.equals(s2)); // equals() కాల్ అవుతుంది
	        System.out.println("S1 HashCode: " + (s1==s2));
	    }
	}

	class Student {
	    private int id;
	    private String name;

	    public Student(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }
		@Override
		public String toString() {
	        return "Student[ID=" + id + ", Name=" + name + "]";
	    }
@Override
public boolean equals(Object obj) {
	        if (this == obj) {
				return true; 			}
	        if (obj == null || getClass() != obj.getClass()) {
				return false; 
			}
	        Student student = (Student) obj;
	        return id == student.id && name == student.name;
	    }
        @Override
		public int hashCode() {
	        return Objects.hash(id, name);
	    }
	}