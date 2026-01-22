package hashMap;

import java.util.HashMap;

public class Test2 {

	public static void main(String[] args) {
		HashMap hm = new HashMap();
		hm.put(1000, "bahubali");
		hm.put(2000, "salaar");
		hm.put(3000, "kalki");
		hm.put(4000, "spirit");

		System.out.println(hm);
		HashMap hm1 = new HashMap(hm);
		System.out.println(hm1);
	}

}
