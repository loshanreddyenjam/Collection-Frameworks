package sortedSet;

import java.util.SortedSet;
import java.util.TreeSet;

public class Test2 {

	public static void main(String[] args) {
		SortedSet ss = new TreeSet();
		ss.add(400);
		ss.add(200);
		ss.add(100);
		ss.add(500);
		ss.add(300);

		System.out.println(ss);
		System.out.println(ss.first());
		System.out.println(ss.last());
		System.out.println(ss.headSet(300));
		System.out.println(ss.tailSet(200));
		System.out.println(ss.subSet(200, 400));
	}

}
