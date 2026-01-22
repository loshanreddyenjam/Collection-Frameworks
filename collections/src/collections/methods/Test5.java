package collections.methods;

import java.util.ArrayList;

public class Test5 {

	public static void main(String[] args) {
		
		ArrayList al = new ArrayList();

		al.add("srh");
		al.add("rcb");
		al.add("csk");
		al.add("mi");
		
		System.out.println(al);
		
		System.out.println();
		
		Object values[]=al.toArray();
		for(Object data: values) {
			System.out.println(data);
		}
		
		
		
	}

}
