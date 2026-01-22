package weakHashMap;

import java.util.HashMap;
import java.util.WeakHashMap;

class B {
	B() {
		System.out.println("It execute object creating time");
	}

	@Override
	protected void finalize() {
		System.out.println("destroy the object");
	}

	@Override
	public String toString() {
		return "prabhas";
	}

}

public class Test2 {

	public static void main(String[] args) {

		B b1 = new B();
		HashMap hm = new HashMap();
		hm.put(b1, "salaar");
		System.out.println("Before garbage collector  :" + hm);
		b1 = null;
		System.gc();
		System.out.println("After garbage collector  :" + hm);

		System.out.println();

		B b2 = new B();
		WeakHashMap whm = new WeakHashMap();
		whm.put(b2, "salaar");
		System.out.println("Before garbage collector  :" + whm);
		b2 = null;
		System.gc();
		System.out.println("After garbage collector  :" + whm);

	}

}
