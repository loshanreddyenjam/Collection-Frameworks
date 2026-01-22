package treeSet;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {

		TreeSet ts = new TreeSet();
		ts.add("srh");
		ts.add("rcb");
		ts.add("csk");
		ts.add("kkr");
		System.out.println(ts);
		ts.add("srh");
		System.out.println(ts);
	//	ts.add(null);--->java.lang.NullPointerException
	//	ts.add(100);   ---->java.lang.ClassCastException
		System.out.println(ts);

	}

}
