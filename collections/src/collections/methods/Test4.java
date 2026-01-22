package collections.methods;

import java.util.ArrayList;

public class Test4 {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();

		al.add("srh");
		al.add("rcb");
		al.add("csk");
		
		System.out.println(al);
		System.out.println(al.size());
		System.out.println(al.isEmpty());
		al.clear();
		System.out.println(al.isEmpty());
		System.out.println(al);
		
	}

}
