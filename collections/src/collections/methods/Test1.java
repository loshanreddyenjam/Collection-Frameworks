package collections.methods;

import java.util.HashSet;

public class Test1 {

	public static void main(String[] args) {

		HashSet hs = new HashSet();

		hs.add("srh");
		hs.add("csk");
		hs.add("rcb");
		System.out.println(hs.add("rr"));// true
		System.out.println(hs.add("rr"));// false
		System.out.println(hs);

		// addAll();
		HashSet hs1 = new HashSet();

		hs1.add("mi");
		hs1.add("kkr");
		hs1.add("Lsg");

		System.out.println(hs1);

		System.out.println(hs.addAll(hs1));// true

		System.out.println(hs);
	}

}
