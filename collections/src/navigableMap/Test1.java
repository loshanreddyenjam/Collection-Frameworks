package navigableMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class Test1 {

	public static void main(String[] args) {
	NavigableMap nm=new TreeMap();
	nm.put("C", "chiru");
	nm.put("D", "devarakonda ");
	nm.put("B", "balayya");
	nm.put("p", "prabhas");
	nm.put("A", "akhil");
	System.out.println(nm);
	System.out.println(nm.descendingMap());
	System.out.println(nm.ceilingKey("C"));
	System.out.println(nm.higherKey("C"));
	System.out.println(nm.floorKey("C"));
	System.out.println(nm.lowerKey("C"));
	System.out.println(nm.pollFirstEntry());
	System.out.println(nm.pollLastEntry());
	System.out.println(nm);
	}

}
