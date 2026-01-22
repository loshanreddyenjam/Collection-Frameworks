package identityHashMap;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		Integer n1 = new Integer(10);
		Integer n2 = new Integer(10);

		HashMap hm = new HashMap();
		hm.put(n1, "prabhas");
		hm.put(n2, "salaar"); // n1.equals(n2); true
		System.out.println(hm);

		System.out.println();
		IdentityHashMap ihm = new IdentityHashMap();
		ihm.put(n1, "prabhas");
		ihm.put(n2, "salaar");// n1==n2; false
		System.out.println(ihm);

	}

}
