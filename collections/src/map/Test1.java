package map;
import java.util.*;
public class Test1 {

	public static void main(String[] args) {
		
		Map m1= new HashMap();
		
		m1.put(111,"prabhas" );
		m1.put(222,"ntr" );
		m1.put(333,"ram" );
		m1.put(444, "yash");
		
		System.out.println(m1);
		
		Map m2=new HashMap();
		m2.putAll(m1);
		
		System.out.println(m2);
		//size();
		System.out.println(m2.size());
		//get();
		System.out.println(m2.get(333));
		
		//remove();
		m2.remove(333);
		System.out.println(m2);
		
		System.out.println(m2.isEmpty());
		m2.clear();
		
		System.out.println(m2.isEmpty());
		System.out.println();
		//containsKey(); ,containsValue();
		System.out.println(m1.containsKey(222));
		System.out.println(m1.containsKey(555));
		System.out.println(m1.containsValue("ntr"));
		System.out.println(m1.containsValue("thalapathy"));
	
		
	}

}
