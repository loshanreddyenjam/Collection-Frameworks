package cursorsORiterators.enumeration;

import java.util.Enumeration;
import java.util.Vector;

public class Test1 {

	public static void main(String[] args) {

		Vector v = new Vector();
		v.add("srh");
		v.add("rcb");
		v.add("csk");
		v.add("kkr");

		System.out.println(v);

		Enumeration en = v.elements();

		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}

	}

}
