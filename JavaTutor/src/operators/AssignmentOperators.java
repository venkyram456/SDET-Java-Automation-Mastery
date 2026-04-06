package operators;

public class AssignmentOperators {

	public static void main(String[] args) {

//double height = 5.6;
//int age = 32;
//
// height += 26;
// System.out.println(height);
//
//double result = 55.0;
//result -= height;
//System.out.println(result);

int x = 3;
int y = 2;
int z;

z = ++x + x++ - --y + y-- + ++x + --y;

int a = 1;
int b = 2;
int c;

c = a-- - --b + ++a - b-- + ++b;

System.out.println(a);
System.out.println(b);
System.out.println(c);


	}

}
