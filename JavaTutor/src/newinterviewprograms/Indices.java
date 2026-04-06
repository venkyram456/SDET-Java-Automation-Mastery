package newinterviewprograms;

public class Indices {

	public static void main(String[] args) {
		// when we add two number ,we shd get 9 ,then printing index of two numbers is indices
		
		 int[] nums = {2, 7, 11, 15};
		 int target = 9;
		 for (int i = 0; i < nums.length; i++) {
			 if(i+1<nums.length) {
				 if(target==nums[i]+nums[i+1]) {
					 System.out.println("indices are "+i+","+(i+1));
				 }
			 }
			
		}

	}

}
