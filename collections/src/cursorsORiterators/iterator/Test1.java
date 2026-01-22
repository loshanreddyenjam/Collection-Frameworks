package cursorsORiterators.iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Test1 {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();
		al.add("smriti");
		al.add("richa");
		al.add("perry");
		al.add("shreyanka");

		System.out.println(al);

		Iterator ir = al.iterator();

		while (ir.hasNext()) {
			String str = (String) ir.next();

			if (str.equals("perry")) {
				ir.remove();
			}
			System.out.println(str);

		}
		System.out.println(al);
	}

}
