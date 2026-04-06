package ternary;

public class Assignment2 {
public static void main(String[] args) {
	
	
	int a,b,c;
	a =65;
	b=85;
	c=90;
	
	String max = (a>b&&a>c)?"a is greater":(b>c)?"b is greater":"c is greater";
	System.out.println(max);
}
}
