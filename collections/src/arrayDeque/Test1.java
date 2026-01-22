package arrayDeque;

import java.util.ArrayDeque;

public class Test1 {

	public static void main(String[] args) {
	ArrayDeque aq=new ArrayDeque();
	aq.add(200);
	aq.add(400);
	aq.add(100);
	aq.add(300);
	aq.add(500);
	System.out.println(aq);
	aq.add(200);
	System.out.println(aq);
	//aq.add(null);  //java.lang.NullPointerException
	aq.add("prabhas");
	System.out.println(aq);
	

	}

}
