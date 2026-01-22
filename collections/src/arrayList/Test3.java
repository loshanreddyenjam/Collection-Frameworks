package arrayList;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class Test3 {

	public static void main(String[] args) {
		List l=new ArrayList();
		
		l.add("srh");
		l.add("rcb");
		l.add("csk");
		System.out.println(l);
		System.out.println();
		
		Set s=new HashSet();
		
		s.add("abhishk sharma");
		s.add("kohli");
		s.add("dhoni");
		System.out.println(s);
		System.out.println();
		
		Queue q=new PriorityQueue();
		q.add("All-rounder");
		q.add("batsman");
		q.add("batsman&wk");
		
		System.out.println(q);
		
		ArrayList al1=new ArrayList(l);
		
		System.out.println(al1);
		
		ArrayList al2=new ArrayList(s);
		
		System.out.println(al2);
		
		ArrayList al3=new ArrayList(q);
		
		System.out.println(al3);
	}

}
