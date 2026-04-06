package thiskwithInterface;

import java.util.Arrays;

public interface Car {
	
	public void drive();
	
	default void testing() {
		System.out.println(Arrays.toString(getClass().getDeclaredMethods()));
	}

}
