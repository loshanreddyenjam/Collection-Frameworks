package cursorsORiterators.listIterator;

import java.util.ArrayList;
import java.util.ListIterator;

public class Test2 {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();
		al.add("smriti");
		al.add("richa");
		al.add("perry");
		al.add("shreyanka");

		System.out.println(al);

		ListIterator li = al.listIterator();
		while (li.hasNext()) {
			String str = (String) li.next();
			if (str.equals("perry")) {
				li.add("divine");
			}
			if (str.equals("richa")) {
				li.remove();
			}
			if (str.equals("shreyanka")) {
				li.set("grace harris");
			}
			System.out.println(str);
		}
		System.out.println(al);
	}
}