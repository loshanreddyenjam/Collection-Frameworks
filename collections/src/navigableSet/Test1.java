package navigableSet;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		NavigableSet ns = new TreeSet();

		ns.add(100);
		ns.add(200);
		ns.add(300);
		ns.add(400);
		ns.add(500);

		System.out.println(ns);
		System.out.println(ns.descendingSet());
		System.out.println(ns.ceiling(300));
		System.out.println(ns.higher(300));
		System.out.println(ns.floor(300));
		System.out.println(ns.lower(300));
		System.out.println(ns.pollFirst());
	   System.out.println(ns.pollLast());
	   
	   System.out.println(ns);

	}

}
