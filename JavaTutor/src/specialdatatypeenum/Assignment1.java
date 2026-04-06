package specialdatatypeenum;

public class Assignment1 {
	public static void main(String[] args) {
		
		enum directions{
			NORTH,SOUTH,EAST,WEST;
			
			
		}
		
		directions dir = directions.EAST;
		
		directions val[] = directions.values();
		for (directions directions2 : val) {
			System.out.println("constants in directions are "+directions2);
			
		}
		
		switch(dir) {
		case NORTH->System.out.println("Heading towards the mountains.");
		case SOUTH->System.out.println("Heading towards the beach.");
		case EAST->System.out.println("Watching the sunrise.");
		case WEST->System.out.println("Watching the sunset.");
		}
		
		
		
		
		
	}
	
	

}
