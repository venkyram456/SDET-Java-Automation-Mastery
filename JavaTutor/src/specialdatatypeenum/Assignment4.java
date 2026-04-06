package specialdatatypeenum;

public class Assignment4 {
	
	enum UserRole{
		ADMIN(true),EDITOR(true),VIEWER(false);
		
		boolean role;
		
		private UserRole(boolean role) {
			this.role = role;
		}
		
		public boolean canEdit() {
			return role;
		}
		
		
	}

	public static void main(String[] args) {
		
		UserRole role[] = UserRole.values();
		for (UserRole userRole : role) {
			System.out.printf("User = %s and his role of editing %b",userRole.name(),userRole.role);
			System.out.println("");
		}

	}

}
