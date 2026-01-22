package hashSet;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {

		List list= new ArrayList();

		list.add("srh");
		list.add("rcb");
		list.add("csk");
		list.add("mi");
	
		System.out.println(list);

		HashSet hashset = new HashSet(list);
		System.out.println(hashset);

		System.out.println();

		Set s = new HashSet();
		s.add("srh");
		s.add("rcb");
		s.add("csk");
		s.add("mi");
		System.out.println(s);

		HashSet hs2 = new HashSet(s);
		System.out.println(hs2);

		System.out.println();

		Queue q = new PriorityQueue();
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		System.out.println(q);

		HashSet hs3 = new HashSet(q);
		System.out.println(hs3);

	}

}
