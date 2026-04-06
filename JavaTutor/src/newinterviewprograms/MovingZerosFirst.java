package newinterviewprograms;

public class MovingZerosFirst {

	public static void main(String[] args) {
		int[] arr = {1, 0, 2, 0, 3, 0, 4};
	      String zero = "";
	      String nonZero = "";
	      for(int i=0;i<arr.length;i++){
	          if(arr[i]==0){
	              zero += arr[i]+",";
	          }
	          else{
	              nonZero += arr[i];
	              if(i<arr.length-1){
	                nonZero += ",";  
	              }
	          }
	          
	      }
	       System.out.println(zero+nonZero);
	}

}
