package list.methods;

//import java.util.ArrayList;
//import java.util.List;
import java.util.*;
public class Test1 {

	public static void main(String[] args) {
	
		List list=new ArrayList();
		
		//add();
		list.add(0, "srh");
		list.add(1,"csk");
		list.add(2,"rcb");
		
		System.out.println(list);
		
		//addAll();
		
		List list1=new ArrayList();
		
		list1.add("kkr");
		list1.add("mi");
		list1.add("RR");
		
		System.out.println(list1);
		
		list.addAll(3, list1);
		
		System.out.println(list);
		
		
		
	}

}
