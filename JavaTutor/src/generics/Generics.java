package generics;
import java.util.ArrayList;
import java.util.List;

public class Generics {

	public static void main(String[] args) {
		
//		Box<Almond> almond = new Box<>(10);
//		almond.add(new Almond("cl almond"));
//		
//		
		swap(23.44,34.66);
		
		List<Number> list = new ArrayList<>();
		add(list);
		
		

	}
	
	public static <T extends Number> void swap(T i, T j) {
		System.out.println("i vlaue before swaping is "+ i +" after "+j);
		T temp;
		temp = i;
		i = j;
		j = temp;
		
		System.out.println("j vlaue before swaping is "+ i +" after "+j);
		
	}
	
	
	
	
	public static  void add(List<? super Integer> list) {
		for (Object t : list) {
			System.out.println(t);
		}
	}
	
	
}

class Almond{
	String name;
	
	public Almond(String name) {
		this.name = name;
	}
}

class Cashew{
	String name;
	
	public Cashew(String name) {
		this.name = name;
	}
}

class Box<T>{
	T almonds[];
	int index;
	
	public Box(int size) {
		almonds = (T[])new Object[size];
		index = 0;
	}
	
	public void add(T almond) {
		almonds[index] = almond;
		index++;
	}
	
	public T get(int i) {
		return almonds[i];
	}
}
