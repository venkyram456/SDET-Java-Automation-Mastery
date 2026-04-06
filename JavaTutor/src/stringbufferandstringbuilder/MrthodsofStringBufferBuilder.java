package stringbufferandstringbuilder;

public class MrthodsofStringBufferBuilder {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("venky");
		//sb.insert(3, "Bat");
		//sb.delete(0, 4);	
		sb.ensureCapacity(50);
		System.out.println(sb.capacity());

	}

}
