package map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test2 {

	public static void main(String[] args) {
	Map m1= new HashMap();
		
		m1.put(111,"prabhas" );
		m1.put(222,"ntr" );
		m1.put(333,"ram" );
		m1.put(444, "yash");
		m1.put(null, 555);
		m1.put(null, 666);
		m1.put(777, null);
		m1.put(888,null );
		m1.put(777, "puneeth");
		System.out.println(m1);
		
		Collection c=m1.values();
		System.out.println(c);
		
		Set s=m1.keySet();
		
		System.out.println(s);
		

	}

}
