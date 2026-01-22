package arrayList;

import java.util.ArrayList;

public class Test1 {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();
		
		al.add("Srh");
		al.add("rcb");
		al.add("csk");
		al.add("kkr");
		al.add("srh");
		System.out.println(al);
		
		al.add(2);
		al.add(1);
		al.add(5);
		al.add(2);
		System.out.println(al);
		al.add(true);
		al.add(false);
		al.add(2.33);
		al.add(null);
		al.add(null);
		al.add(null);
		System.out.println(al);
		
		

	}

}
