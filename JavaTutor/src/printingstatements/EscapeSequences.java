package printingstatements;

public class EscapeSequences {

	public static void main(String[] args) throws InterruptedException {
		//\n	Newline	Moves the cursor to the beginning of the next line.
		
		System.out.print("venky\n");
		
		//\t	Tab	Inserts a horizontal tab (usually 4 or 8 spaces).
		
		System.out.println("Name:\tVenky");
		System.out.println("ID:\t1234");
		
		//\"	Double Quote	Allows you to put a " inside a String literal.
		
		//System.out.println("He said "Hello""); give compile time error
		
		System.out.println("He said \"Hello\"");
		System.out.println("\" \"");
		
		//\\	Backslash	Allows you to print a literal ** character.
		
		System.out.println("venky\\"); //gives back slash output is venky\
		
		//\'	Single Quote	Used for character literals (e.g., '\' ').
		
		System.out.println("\'A \'");
		
		//\b	Backspace	Deletes the character immediately before it.
		// if we use println it goes to next line ,but if we use \b cursor will at the same line
		
		System.out.println("venky\b");
		
		String message = """
			    "Hello," said Venky.
			    This is on a new 'line'
			    without using any \n!
			    """;// by using """ we dont have to use \" or \n or \'
		System.out.println(message);
		
	}

}
