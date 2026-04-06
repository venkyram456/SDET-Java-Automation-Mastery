package arraySingleDemensional;

public class SumOfElements {

	public static void main(String[] args) {
		
		String input = "java is super";
	       // String input1[] = input.split("");
	       char ch[] = input.toCharArray();
	        int sum = 0;
	        for(int i=0;i<ch.length;i++){
	            System.out.println(ch[i]);
	            //break;
	            sum = i;
	        }
	        System.out.println(sum);
		
	}

}
