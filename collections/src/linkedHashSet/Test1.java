package linkedHashSet;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		HashSet hs= new HashSet();
		hs.add("prabhas");
		hs.add("ntr");
		hs.add("thalapathy");
		hs.add("ram");
		
		System.out.println(hs);
		System.out.println();
		
		LinkedHashSet lhs=new LinkedHashSet();

		lhs.add("prabhas");
		lhs.add("ntr");
		lhs.add("thalapathy");
		lhs.add("ram");
		
		System.out.println(lhs);
	}

}
