package set;

import java.util.HashSet;
import java.util.Set;

public class Test1 {

	public static void main(String[] args) {

		Set s = new HashSet();

		s.add("srh");
		s.add("csk");
		s.add("rcb");
		s.add("mi");

		System.out.println(s);

		s.add("srh");
		s.add("rcb");
		System.out.println(s);
		s.add(100);
		s.add(200);
		System.out.println(s);

		s.add(null);
		s.add(null);

		System.out.println(s);
	}

}
