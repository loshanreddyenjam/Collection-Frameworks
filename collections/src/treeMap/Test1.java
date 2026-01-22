package treeMap;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		TreeMap tm = new TreeMap();
		tm.put(3, "csk");
		tm.put(5, "rr");
		tm.put(1, "srh");
		tm.put(2, "rcb");
		tm.put(4, "kkr");

		System.out.println(tm);
		// tm.put("mi",6 );//java.lang.ClassCastException
		// tm.put(null,"lsg" ); //java.lang.NullPointerException

		tm.put(8, "gt");
		System.out.println(tm);

	}

}
