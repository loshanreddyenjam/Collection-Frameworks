package vector;

import java.util.Vector;

public class Test1 {

	public static void main(String[] args) {

		//default incremental ratio
		Vector v = new Vector(5);
		System.out.println(v.capacity());

		for (int i = 0; i < 7; i++) {
			v.add(i);
		}
		System.out.println(v.capacity());

		for (int i = 0; i < 11; i++) {
			v.add(i);

		}
		System.out.println(v.capacity());

		for (int i = 0; i < 21; i++) {
			v.add(i);

		}
		System.out.println(v.capacity());
		
		for (int i = 0; i < 31; i++) {
			v.add(i);

		}
		System.out.println(v.capacity());
		
		
		for (int i = 0; i < 41; i++) {
			v.add(i);

		}
		System.out.println(v.capacity());
	}
}