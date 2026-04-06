package Encapsulation;

public class Student {
	
	private int rollno;
	private String name;
	private boolean isattended;
	
	public Student(int rollno ) {
		this.rollno = rollno;
	}
	
	public void setStudentAttendedClass(boolean status) {
		if(!isattended)
			isattended = status;
		System.out.println("Student with rollno " + rollno+"  attend class = "+isattended );
	}
	
	public int getRollno() {
		System.out.println("Student with rollno "+rollno);
		return rollno;
		
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
		System.out.println("Student with rollno "+rollno);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		name = name;
	}

	public boolean getStudentAttendence() {
		System.out.println("Teacher accesed the student attendence");
		return isattended;
	}

}
