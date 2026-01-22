package collections.methods;

import java.util.ArrayList;



public class Test6 {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();

		al.add("srh");
		al.add("rcb");
		al.add("csk");
		al.add("mi");
		
		System.out.println(al);
		System.out.println(al.contains("srh"));

		
		
		ArrayList al1=new ArrayList();
		al1.add("srh");
		al1.add("rcb");
		al1.add("Lsg");
		
		System.out.println(al1);
		
		System.out.println(al.containsAll(al1));//false
	}

}
