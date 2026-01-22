package collections.methods;

import java.util.ArrayList;

public class Test3 {

	public static void main(String[] args) {
		
		//reatainAll();		
		ArrayList al = new ArrayList();

		al.add("srh");
		al.add("rcb");
		al.add("csk");

		System.out.println(al);

		ArrayList al1 = new ArrayList();
		al1.add("rcb");
		al1.add("kkr");
		al1.add("mi");
		al1.add("csk");

		System.out.println(al1);
		
		System.out.println(al.retainAll(al1));

		System.out.println(al);
	}

}
