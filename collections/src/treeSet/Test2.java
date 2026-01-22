package treeSet;

import java.util.*;

public class Test2 {

	public static void main(String[] args) {
		List l = new ArrayList();
		l.add(400);
		l.add(500);
		l.add(100);
		l.add(200);
		l.add(300);

		System.out.println(l);

		TreeSet ts = new TreeSet(l);
		System.out.println(ts);

		System.out.println();

		Set s = new HashSet();
		s.add("srh");
		s.add("rcb");
		s.add("csk");
		s.add("kkr");
		System.out.println(s);
		TreeSet ts1 = new TreeSet(s);
		System.out.println(ts1);

		Queue q = new PriorityQueue();
		q.add(4000);
		q.add(3000);
		q.add(5000);
		q.add(1000);
		q.add(2000);

		System.out.println(q);
		TreeSet ts2 = new TreeSet(q);
		System.out.println(ts2);

	}

}
