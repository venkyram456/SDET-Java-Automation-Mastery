package wrapperclass;

import java.util.ArrayList;
import java.util.List;

public class BoxingAndUnboxing {

	public static void main(String[] args) {
		
		int i = 20;
		
		Integer boxing = new Integer(i);
		//( or )
        Integer boxing1 = Integer.valueOf(i);//these two are called boxing
        
        Integer autoBoxing = i;//this is called autoboxing
        
        int unboxing = boxing.intValue();//unboxig
        int unboxing1 = boxing;//auto unboxing
        
        List<Integer> wrap = new ArrayList<>();
        wrap.add(45);
        wrap.add(Integer.valueOf(34));//auto boxing
        wrap.add(new Integer(45));
        
        int age = wrap.get(1);//auto unboxing
        System.out.println(age);
        
        String age1 = "32";
        int converting = Integer.valueOf(age1);
	}

}
