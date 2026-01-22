package sortedSet;
import java.util.*;
public class Test1 {

	public static void main(String[] args) {
		SortedSet ss=new TreeSet();
		ss.add(400);
		ss.add(200);
       ss.add(100);
       ss.add(500);
       ss.add(300);
     
       System.out.println(ss);
       
       ss.add(500);
       System.out.println(ss);
       
      // ss.add("sss");
      // System.out.println(ss);
       
    //   ss.add(null);
     //  System.out.println(ss);
       
       
	}

}
