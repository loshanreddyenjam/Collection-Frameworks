package linkedList;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		LinkedList ll = new LinkedList();
		ll.add("prabhas");
		ll.add("ntr");
		ll.add("bunny");
		ll.add("nani");
		ll.add("ramcharan");
		System.out.println(ll);

		ll.addFirst("yash");
		System.out.println(ll);
		ll.addLast("roshan");

		System.out.println(ll);
		System.out.println();
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());

		System.out.println();
		System.out.println(ll);
		ll.removeFirst();
		System.out.println(ll);
		ll.removeLast();
		System.out.println(ll);

	}

}
