package hashMap;

import java.util.HashMap;

public class Test1 {

	public static void main(String[] args) {
		HashMap hm=new HashMap();
		hm.put(1000, "bahubali");
		hm.put(2000, "salaar");
		hm.put(3000, "kalki");
		hm.put(4000,"spirit" );
		System.out.println(hm);
		hm.put(5000, null);
		hm.put(6000, null);
		System.out.println(hm);
		hm.put(1000,"bahubali-2" );
		System.out.println(hm);
		hm.put("salaar-2", 7000);
		System.out.println(hm);

	}

}
