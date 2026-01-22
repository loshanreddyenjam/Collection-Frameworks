package queues;

import java.util.PriorityQueue;
import java.util.Queue;

public class Test1 {

	public static void main(String[] args) {
		Queue q = new PriorityQueue();
		q.offer("srh");
		q.offer("rcb");
		q.offer("csk");
		q.offer("kkr");
		q.offer("mi");
		System.out.println(q);
		q.offer("srh");
		System.out.println(q);
		// q.offer(null);//java.lang.NullPointerException
		// q.offer(100);//java.lang.ClassCastException:

		System.out.println(q.poll());
		System.out.println(q);
		System.out.println(q.remove());
		System.out.println(q);
		System.out.println(q.peek());
		System.out.println(q.element());

		System.out.println();
		Queue q1 = new PriorityQueue();
		System.out.println(q1.poll());// null
		// System.out.println(q1.remove());//java.util.NoSuchElementException

		System.out.println(q1.peek());// null
		// System.out.println(q1.element());//java.util.NoSuchElementException

	}

}
