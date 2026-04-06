package Interface;

import java.util.Objects;

public class ObjecMethods {
	public static void main(String[] args) {
		 Student s1 = new Student(101, "Arjun");
	        Student s2 = new Student(101, "Arjun");
	        
	        String s = new String("venky");

	        String v = new String("venky");
	        System.out.println(s==v);
//	        System.out.println(s1); // toString() కాల్ అవుతుంది
//	        System.out.println("S1 and S2 are equal: " + s1.equals(s2)); // equals() కాల్ అవుతుంది
//	        System.out.println("S1 HashCode: " + (s1==s2));
	    }
	}

	class Student {
	    private int id;
	    private String name;

	    public Student(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }

	    // 1. toString() Override చేయడం
	    // ఇది లేకపోతే Student@15db9742 అని ప్రింట్ అవుతుంది
	    
	    @Override
		public String toString() {
	        return "Student[ID=" + id + ", Name=" + name + "]";
	    }

	    // 2. equals() Override చేయడం
	    // ఇద్దరు స్టూడెంట్స్ ఐడిలు సమానమైతే వారు ఒక్కరే అని అర్థం
	    
	   
//		@Override
		@Override
		public boolean equals(Object obj) {
	        if (this == obj) {
				return true; // ఒకే మెమరీ అడ్రస్ అయితే true
			}
	        if (obj == null || getClass() != obj.getClass()) {
				return false; // రకాలు వేరైతే false
			}
	        Student student = (Student) obj;
	        return id == student.id && name == student.name;
	    }

	    // 3. hashCode() Override చేయడం
	    // equals() మార్చినప్పుడు ఖచ్చితంగా hashCode() కూడా మార్చాలి
	   
//	    @Override
		@Override
		public int hashCode() {
	        return Objects.hash(id, name);
    }
}
