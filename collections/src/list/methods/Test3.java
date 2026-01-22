package list.methods;

import java.util.ArrayList;
import java.util.List;

public class Test3 {

	public static void main(String[] args) {

		//remove()
		List list = new ArrayList();

		list.add(0, "srh");
		list.add(1, "csk");
		list.add(2, "rcb");
		
	System.out.println(list);
	
	System.out.println(list.remove(1));//csk
	System.out.println(list);//[ srh ,rcb ]
	
		System.out.println(list.remove(1));//rcb
		System.out.println(list);

	}

}
