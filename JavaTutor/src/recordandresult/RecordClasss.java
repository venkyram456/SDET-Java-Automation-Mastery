package recordandresult;

public class RecordClasss {
	
	record Student (int id,String name) {
}
	public static void main(String[] args) {
		Student rec = new Student(303,"venky");
		Student rec1 = new Student(303,"venky");
		System.out.println(rec);
		System.out.println(rec.equals(rec1));
		}
}


	








