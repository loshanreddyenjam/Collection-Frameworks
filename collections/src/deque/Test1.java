package deque;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		Deque dq = new ArrayDeque();
		dq.add(4000);
		dq.add(1000);
		dq.add(3000);
		dq.add(2000);
		System.out.println(dq);
		dq.addFirst(6000);
		dq.addLast(7000);
		System.out.println(dq);
		System.out.println(dq.removeFirst());
		System.out.println(dq.removeLast());
		System.out.println(dq);
		System.out.println(dq.getFirst());
		System.out.println(dq.getLast());

	}

}
