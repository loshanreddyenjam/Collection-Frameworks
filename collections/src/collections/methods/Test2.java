package collections.methods;

import java.util.ArrayList;

public class Test2 {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		
		al.add("srh");
		al.add("rcb");
		al.add("csk");
		
		System.out.println(al);
		System.out.println(al.remove("csk"));
		System.out.println(al);
		
		//removeAll();
		
		ArrayList al1=new ArrayList();
		al1.add("rcb");
		System.out.println(al1);
		System.out.println(al.removeAll(al1));
		System.out.println(al);
				
	}

}
