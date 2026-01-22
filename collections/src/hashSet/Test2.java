package hashSet;
import java.util.*;
public class Test2 {

	public static void main(String[] args) {
		HashSet hs= new HashSet();
		hs.add("prabhas");
		hs.add("ntr");
		hs.add("thalapathy");
		hs.add("ram");
		System.out.println(hs);
		
		hs.add("prabhas");
		System.out.println(hs);
		hs.add(null);
		hs.add(null);
		System.out.println(hs);
		hs.add(2000);
		hs.add(30.00);
		
		System.out.println(hs);

	}

}
