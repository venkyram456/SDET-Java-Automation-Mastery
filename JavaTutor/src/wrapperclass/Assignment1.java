package wrapperclass;

import java.util.ArrayList;

public class Assignment1 {

	public static void main(String[] args) {
		ArrayList<Integer> wrap = new ArrayList<>();
		wrap.add(34);
		wrap.add(23);
		
		String num = "150";
		int num1 = Integer.parseInt(num);
		
		
		String doub = "3.14";
		double doub1 = Double.parseDouble(doub);
		
		System.out.println(wrap.get(1));
		System.out.println(num1);
		System.out.println(doub1);
	}

}
