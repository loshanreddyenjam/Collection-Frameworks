package vector.stack;

import java.util.*;

public class Test1 {

	public static void main(String[] args) {
		Stack s = new Stack();

		s.push("srh");
		s.push("csk");
		s.push("rcb");
		s.push("kkr");
		s.push("mi");

		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());//mi
		System.out.println(s.peek());//kkr
		System.out.println(s.search("kkr"));//1
		System.out.println(s.search("rcb"));//2
		System.out.println(s.search("srh"));//4
		
		

	}

}
