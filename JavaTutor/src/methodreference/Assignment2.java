package methodreference;

import java.util.Arrays;
import java.util.List;

public class Assignment2 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(5,12,8,20,7,15);
		
		 int sum[] = {0};
		
		num.forEach(n->{
		if(n>10) {
			sum[0] += n;
			}
		else {
			System.out.println(n+"  this num is less than 10 " );
		}
		});
		
		System.out.println(Arrays.toString(sum));
		
		

	}
	
	

}
