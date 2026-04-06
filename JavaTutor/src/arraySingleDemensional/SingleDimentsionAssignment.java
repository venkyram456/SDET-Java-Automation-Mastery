package arraySingleDemensional;

public class SingleDimentsionAssignment {

	public static void main(String[] args) {


		String menuA[] = {"Pizza", "Sold Out", "Burger"};

		String menuB[] = {"Pasta", "Sold Out", "Salad"};
		
		String cominedMenu[] = new String[menuA.length + menuB.length];
		System.arraycopy(menuA, 0, cominedMenu, 0, menuA.length);
		System.arraycopy(menuB, 0, cominedMenu, menuA.length, menuB.length);
		
		String skip = "Sold Out";
		
		for(int i=0;i<cominedMenu.length;i++) {
			if(cominedMenu[i].equalsIgnoreCase(skip)) {
				continue;
			}
			System.out.print("\""+cominedMenu[i]+"\"");
			if(i<cominedMenu.length-1) {
				System.out.print(",");
			}
		}

	}

}
