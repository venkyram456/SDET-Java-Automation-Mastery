package collectionsFrame;

import java.util.Iterator;
import java.util.Vector;

public class AssignmentVector1 {

	public static void main(String[] args) {
		
		Vector<Integer> marks = new Vector<>();
		marks.add(75);
		marks.add(88);
		marks.add(92);
		marks.add(45);
		System.out.println(marks.size());
		System.out.println(marks.capacity());
		marks.insertElementAt(100, 0);
		marks.removeElementAt(marks.size()-1);
	    System.out.println(marks.firstElement());
	    System.out.println(marks.lastElement());
	    System.out.println(marks);
	    

	}

}
