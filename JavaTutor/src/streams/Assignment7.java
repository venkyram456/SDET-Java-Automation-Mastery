package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Assignment7 {
   
	public static void main(String[] args) {
		
		
	
		
		List<Studentt> studends = Arrays.asList(
				new Studentt("Alice", 85),
			    new Studentt("Bob", 92),
			    new Studentt("Charlie", 78),
			    new Studentt("David", 95)
				
				
				);
		
		
	studends.stream().sorted(Comparator.comparing(Studentt::getScore).reversed()).limit(2).forEach(s->System.out.println(s.name));
				
		
	}

}

class Studentt{
	String name;
	int score;
	
	public Studentt(String name,int score) {
		this.name = name;
		this.score = score;
	}
	
	public String getName() {
		return name;
	}
	
	public int getScore() {
		return score;
	}
}
