package constructors;

public class Constructor1 {

	String schoolName = "vivek";
	String schoolAddress = "Bangalore";
	String schoolManagementType = "public school";
	String schoolLevel = "pro";
	int schoolFees = 50000;

	String studentName;
	String studentGrade;
	int studentId;
	int studentAge;
	String fessPaidStatus;

	public static void main(String[] args) {
		Constructor1 schoolDetails = new Constructor1("VANI ENGLISH SCHOOL KGF","Vivek Nagar, Kolar Gold Fields, Karnataka 563122, India","Private School","Middle School (VI-VIII)",30500);
		Constructor1 schoolDetails1 = new Constructor1();
		Constructor1 student = new Constructor1("Venkatesh R","10th",203,15,"PAID");
		schoolDetails.details();
		//schoolDetails1.details();
		//student.StudentDetails();
	}

	public Constructor1() {
		this("The Jain International School - TJIS KGF","Krishnapuram, Oorgaumpet Port, KGF, Bangalore, Karnataka 563121, India","Private School","Middle School (VI-VIII)",50000);

	}

	public Constructor1(String schoolName,String schoolAddress,String schoolManagementType,String schoolLevel,int schoolFees) {
		this.schoolName = schoolName;
		this.schoolAddress = schoolAddress;
		this.schoolManagementType = schoolManagementType;
		this.schoolLevel = schoolLevel;
		this.schoolFees = schoolFees;
//System.out.println("School details are printed");
	}

	public Constructor1(String studentName,String studentGrade,int studentId,int studentAge,String fessPaidStatus) {
		this.studentName = studentName;
		this.studentGrade = studentGrade;
		this.studentId = studentId;
		this.studentAge = studentAge;
		this.fessPaidStatus = fessPaidStatus;
	}

	public void details() {
		System.out.println("School Details are :- \n Schoolname = "+schoolName+  "  \n Schooladdress ="+schoolAddress+  "\n School Management Type ="
				+schoolManagementType+ " \n School Level = "+schoolLevel+ " \n Student Fess ="+schoolFees+
				
				"\n-------------------------------------------------------------------------------------------------------"
				
				);

	}
	
	public void StudentDetails() {
		System.out.println("Student Details are :- \n Student Name = "+studentName+  "  \n Student Grade ="+studentGrade+  "\n Student Id ="
				+studentId+ " \n Student Age = "+studentAge+ " \n School Fess Status ="+fessPaidStatus);

	}
}


