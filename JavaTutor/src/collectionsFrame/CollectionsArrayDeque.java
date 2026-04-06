package collectionsFrame;

import java.util.ArrayDeque;
import java.util.Deque;

public class CollectionsArrayDeque {

	public static void main(String[] args) {
		
		Deque<String> q = new ArrayDeque<>();
		q.add("apple");
		q.addFirst("carrot");
		q.addLast("bangalore");
		q.offer("chittoor");
		q.offerFirst("mango");
		q.offerLast("dosa");
		q.poll();
		q.pollFirst();
		q.pollLast();
		
		System.out.println(q);
		
		
	}

}
