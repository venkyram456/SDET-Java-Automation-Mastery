package specialdatatypeenum;

public class Assignment3 {
	
	enum MembershipType{
		BRONZE(5.0) {
			@Override
			public double applyDiscount(double amount) {
				// TODO Auto-generated method stub
				return amount *0.95;
			}
		},SILVER(10.0) {
			@Override
			public double applyDiscount(double amount) {
				// TODO Auto-generated method stub
				return amount * 0.90;
			}
		},GOLD(20.0) {
			@Override
			public double applyDiscount(double amount) {
				
				return amount * 0.80;
			}
		};
		public abstract double applyDiscount(double amount);
		
		double discountAmount;
		
		private MembershipType(double discountAmount ) {
			this.discountAmount =  discountAmount;
		}
		
		public double getDiscount() {
			return discountAmount;
		}
	}
	
	public static void main(String[] args) {
		double purchaseAmount = 1000.0;
		MembershipType val[] = MembershipType.values();
		for (MembershipType type : val) {
			double finalPrice = type.applyDiscount(purchaseAmount);
			System.out.printf("For [TYPE] = %s and discount %.1f   with final price is: [RESULT] = %.1f ",type.name(),type.getDiscount(),finalPrice);
			System.out.println("");
		}
		
	}

    
    }
