package list.methods;

import java.util.ArrayList;
import java.util.List;

public class Test4 {

	public static void main(String[] args) {
		List list = new ArrayList();

		list.add(0, "srh");
		list.add(1, "csk");
		list.add(2, "rcb");
		list.add(3, "srh");
		
		System.out.println(list);
		
		System.out.println(list.indexOf("srh"));
		System.out.println(list.lastIndexOf("srh"));
		
		//set();
		
		System.out.println(list.set(2, "kkr"));
		System.out.println(list.set(3,"rcb" ));
		
		System.out.println(list);

	}

}
