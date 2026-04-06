package streams;

public class StreamsWithPrimitiveDataTypes {

	public static void main(String[] args) {
		int num = 5;
		
		//IntStream.of(1,2,3,4,5,6).forEach(System.out::println);
		//long count = IntStream.rangeClosed(10, 100).filter(n->n%2==0).peek(System.out::println).count();
		//System.out.println(count);
		//IntStream.iterate(1, n->n+2).limit(10).forEach(System.out::println);
		//IntStream.iterate(1, n->n<=50, n->n+3).limit(10).skip(2).forEach(System.out::println);
		//IntStream.generate(()->new Random().nextInt(100)).limit(10).sorted().distinct().forEach(System.out::println);
		
//		IntStream is1 = IntStream.of(1,2,3,4,5,6);
//		IntStream is2 = IntStream.range(10, 20);
//		int ar[] = IntStream.concat(is1, is2).toArray();
//		System.out.println(Arrays.toString(ar));
		
		//Stream.of("venky",1).forEach(System.out::println);
		
		String wor = "venky\nBatman\nBruseWyne";
		
		//wor.lines().limit(2).forEach(System.out::println);
		//wor.lines().map(n->n.length()).forEach(System.out::println);
		wor.chars().mapToObj(s->(char)s).filter(c->"aeiou".indexOf(c)<0).forEach(System.out::println);
		
	
		
		
	
		
		
		
	

	}

}
