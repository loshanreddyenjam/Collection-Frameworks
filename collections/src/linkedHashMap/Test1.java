package linkedHashMap;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Test1 {

	public static void main(String[] args) {
		HashMap hm = new HashMap();  // does not follow insertion order
		hm.put(1000, "bahubali");
		hm.put(2000, "salaar");
		hm.put(3000, "kalki");
		hm.put(4000, "spirit");
		System.out.println(hm);
		
		LinkedHashMap lhm=new LinkedHashMap();  //follow insertion order
		lhm.put(1000, "bahubali");
		lhm.put(2000, "salaar");
		lhm.put(3000, "kalki");
		lhm.put(4000, "spirit");
		System.out.println(lhm);

	}

}
