package thiskeyword;

public class UsingThisKeyword {
	
	//if instance vairables refernce names and method paramaeter refernce name are same then we should use this or else no need to get and set the instance variables
	
	String name = "vikram";

	public static void main(String[] args) {
		UsingThisKeyword nam = new UsingThisKeyword();
		nam.setName("venky");
		System.out.println(nam.getName());

	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

}
