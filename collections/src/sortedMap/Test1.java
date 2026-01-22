package sortedMap;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {

		SortedMap sm = new TreeMap();
		sm.put("C", "chiru");
		sm.put("D", "devarakonda ");
		sm.put("B", "balayya");
		sm.put("p", "prabhas");
		sm.put("A", "akhil");
		// sm.put(100,"ntr" );//java.lang.ClassCastException
		System.out.println(sm);
		System.out.println(sm.headMap("C"));
		System.out.println(sm.tailMap("C"));
		System.out.println(sm.firstKey());
		System.out.println(sm.lastKey());
		System.out.println(sm.subMap("B", "P"));

	}

}
