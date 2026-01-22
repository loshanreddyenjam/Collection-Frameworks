package cursorsORiterators.listIterator;

import java.util.ArrayList;
import java.util.ListIterator;

public class Test1 {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add("smriti");
		al.add("richa");
		al.add("perry");
		al.add("shreyanka");
		
		System.out.println(al);
		ListIterator ltr=al.listIterator();
		
		while(ltr.hasNext()) {
			System.out.println(ltr.nextIndex()+"--"+ltr.next());
			
		}

		System.out.println("------------------------");
		while(ltr.hasPrevious()) {
			System.out.println(ltr.previousIndex()+"--"+ltr.previous());
		}
	}

}
