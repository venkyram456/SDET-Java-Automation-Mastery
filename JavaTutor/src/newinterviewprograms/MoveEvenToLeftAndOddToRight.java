package newinterviewprograms;

public class MoveEvenToLeftAndOddToRight {

	public static void main(String[] args) {
		int[] arr = {3, 2, 4, 7, 10, 8, 1};
	      String even = "";
	      String odd = "";
	      for(int i=0;i<arr.length;i++){
	          if(arr[i]%2==0){
	              even += arr[i]+",";
	          }
	          else{
	              odd += arr[i];
	              if(i<arr.length-1){
	                odd += ",";  
	              }
	          }
	          
	      }
	       System.out.println(even+odd);
	       //----------------------------------------------------------------------------------------
	       
	       int[] arr1 = {3, 2, 4, 7, 10, 8, 1};
	       
	       for(int i=0;i<arr1.length;i++){
	           if(arr[i]%2==0){
	               System.out.print(arr1[i]);
	               System.out.print(",");
	           }
	           
	           }
	           
	           for(int i=0;i<arr1.length;i++){
	           if(arr[i]%2!=0){
	               System.out.print(arr1[i]);
	               if(i<arr.length-1){
	                   System.out.print(",");
	               }
	           }
	           }

	}

}
