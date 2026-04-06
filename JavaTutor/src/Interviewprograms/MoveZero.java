package Interviewprograms;

public class MoveZero {

	public static void main(String[] args) {
		int num[] = {0, 1, 0, 3, 12};//{1, 0, 2, 0, 3};
		String nonzero = "";
		String zero = "";
		for (int i = 0; i < num.length; i++) {
			if(num[i]==0) {
				zero += num[i]+",";
			}
			else {
				nonzero += num[i]+",";
			}
			
		}
		System.out.println(nonzero+zero);
	}

}
