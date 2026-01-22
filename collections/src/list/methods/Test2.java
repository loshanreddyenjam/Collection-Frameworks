package list.methods;

import java.util.ArrayList;
import java.util.List;

public class Test2 {

	public static void main(String[] args) {
		List list = new ArrayList();

		// get();
		list.add(0, "srh");
		list.add(1, "csk");
		list.add(2, "rcb");

		System.out.println(list);

		System.out.println();

		System.out.println(list.get(0));
		System.out.println(list.get(1));
		System.out.println(list.get(2));

		System.out.println();
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));

		}

	}

}
