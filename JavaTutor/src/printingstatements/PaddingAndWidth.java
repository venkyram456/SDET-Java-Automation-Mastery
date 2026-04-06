package printingstatements;

public class PaddingAndWidth {
	public static void main(String[] args) {
		
		double price = 45.50;

		// 1. కేవలం 2 డెసిమల్స్ (No width)
		System.out.printf("|%.2f|%n", price);    
		// Output: |45.50|

		// 2. Width = 10 (మిగిలిన 5 ఖాళీలు ఎడమవైపు వస్తాయి)
		System.out.printf("|%10.2f|%n", price);  
		// Output: |     45.50|

		// 3. Zero Padding (ఖాళీలకు బదులు సున్నాలు)
		System.out.printf("|%010.2f|%n", price); 
		// Output: |0000045.50|

		// 4. Left Alignment (నంబర్ ఎడమవైపు వస్తుంది)
		System.out.printf("|%-10.2f|%n", price); 
		// Output: |45.50     |
		
	}

}
