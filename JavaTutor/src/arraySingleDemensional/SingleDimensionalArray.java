package arraySingleDemensional;

public class SingleDimensionalArray {

	public static void main(String[] args) {

		//		int i[] = new int[4];
		//		i[0]= 20;
		//		i[1] = 30;
		//		i[2] = 40;
		//		i[3] = 50;
		//		
		//		//System.out.println(i[2]);
		//		int sum = 0;
		//		for(int j = 0;j<4;j++) {
		//			sum += i[j];
		//			}
		//		System.out.print(sum);

		//sum of integers

		//		int k[] = {2,5,1,9,6};
		//		int total = 0;
		//		for(int h =0;h<k.length;h++) {
		//			total += k[h];
		//			}
		//		System.out.println(total);

		//		//average of number
		//		int a[] = {2,5,3,9,6};
		//		int average = 0;
		//		for(int b=0;b<a.length;b++) {
		//			average += a[b];
		//		}
		//		System.out.println(average/a.length);
		
////		//merging of two arrays
////		String ar[] = {"chai","cofee"};
////		String ar1[] = {"milk","water","coke"};
////		String merge = "";
////		String merge2 = "";
////		
////		for(int m=0;m<ar.length;m++) {
////			merge += "\"" +ar[m]+  "\",";
////			if(ar[m].equals(ar[1])) {
////			break;	
////			}
////			for(int n=0;n<ar1.length;n++) {
////				merge2 += "\""  +ar1[n]+  "\"";
////				if(n<ar1.length-1) {
////					merge2 += ",";
////				}
////			}
//			
//			
//			
//		}
		//System.out.print(merge+merge2);
		String ar[] = {"chai","coffe"};
		String ar1[] = {"milk","water","coke"};
		
		String comined[] = new String[ar.length+ar1.length];
		System.arraycopy(ar, 0, comined, 0, ar.length);
		System.arraycopy(ar1, 0, comined, ar.length, ar1.length);
		
		for(int i =0;i<comined.length;i++) {
			System.out.print("\""+comined[i]+"\"");
			if(i<comined.length-1) {
				System.out.print(",");
			}
		}
		
		
			
	}

}
