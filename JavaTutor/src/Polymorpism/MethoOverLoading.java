package Polymorpism;

public class MethoOverLoading {

	public static void main(String[] args) {
		MethoOverLoading ad = new MethoOverLoading();
		ad.add(10, 20);
		ad.add();

	}
	
	public int  add() {
		int i = 0;
		System.out.println("Nothing added here");
		return i;
		
	}
	
	public int add(int i, int j) {
		int k = i+j;
		System.out.println(k);
		return k;
	}
	
	public void add(int i, String name) {
		int k =0;
		System.out.println(k);
		//return k;
	}

}
