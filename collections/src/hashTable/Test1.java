package hashTable;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		HashMap hm = new HashMap();

		hm.put(1, "prabhas");
		hm.put(2, "ntr");
		hm.put(3, "AA");
		hm.put(4, "nani");
		hm.put(5, "yash");
		System.out.println(hm);
		hm.put(null, 6);
		hm.put(null, 7);
		hm.put("chiru", 7);
		System.out.println(hm);

		System.out.println();

		Hashtable ht = new Hashtable();
		ht.put(1, "prabhas");
		ht.put(2, "ntr");
		ht.put(3, "AA");
		ht.put(4, "nani");
		ht.put(5, "yash");

		System.out.println(ht);
		ht.put("ram", 6);
		// ht.put(null, 7);//java.lang.NullPointerException:
		ht.put(8, null);// java.lang.NullPointerException
		System.out.println(ht);

	}

}
