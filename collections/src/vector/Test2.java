package vector;

import java.util.Vector;

public class Test2 {

	public static void main(String[] args) {
//our own incremental ratio;
		Vector v = new Vector(5, 2);
		System.out.println(v.capacity());

		for (int i = 1; i < 7; i++) {
			v.add(i);
		}
		System.out.println(v.capacity());// 7

		for (int i = 7; i < 9; i++) {
			v.add(i);
		}
		System.out.println(v.capacity());//9
		
		for (int i = 9; i < 11; i++) {
			v.add(i);
		}
		System.out.println(v.capacity());

		for (int i = 11; i <=16; i++) {
			v.add(i);
		}
		System.out.println(v.capacity());


	}

}
