package comparableandcomparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

record Student(int rollNo, String name, int marks, int mathsMarks, int phyActivity) 
implements Comparable<Student> {

@Override
public int compareTo(Student anotherStudent) {
 return Integer.compare(this.rollNo, anotherStudent.rollNo);
}
}

public class StudentComparator {

	public static void main(String[] args) {
		
		Comparator<Integer> com =(x,y)->y-x;
		
        Integer ar[] = {3,8,1,4,9,5,2,6};
		Arrays.sort(ar,com.reversed());
		//System.out.println(Arrays.toString(ar));
		
		Comparator<Student> studentName = Comparator.comparing(Student::name,Comparator.nullsFirst(Comparator.naturalOrder()));
		Comparator<Student> studentMarks = Comparator.comparing(Student::marks);
		Comparator<Student> studentMaths = Comparator.comparing(Student::mathsMarks);
			
		
		
		Student student[] = {
				new Student(101,"Venky" ,  500 ,  232 ,435),
				new Student(105,"Sita" ,   550 ,  280 ,364),
				new Student(103,"Govinda" ,705 ,  221 ,453),
				new Student(102,"Hanuman" ,950 ,  260 ,632),
				new Student(104, "Rama" ,  550 ,  254 ,378),
				new Student(106, null ,  407 ,  504 ,678)
			};
		
		List<Student> list = new ArrayList<>(Arrays.asList(student));
		
		//name
//		Collections.sort(list,studentName);
//		System.out.println(list);
		
		Collections.sort(list,studentMarks.thenComparing(studentMaths));
		System.out.println(list);
		

	}

}

