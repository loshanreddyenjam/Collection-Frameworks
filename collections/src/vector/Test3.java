package vector;

import java.util.Vector;

public class Test3 {

	public static void main(String[] args) {
		// vector methods

		Vector v = new Vector();
		v.addElement("salaar");
		v.addElement("mirchi");
		v.addElement("kalki");
		v.addElement("bahubali");
		v.addElement("rajasaab");
		System.out.println(v);
		v.removeElement("rajasaab");
		System.out.println(v);
		v.removeElementAt(2);
		System.out.println(v);
		v.removeAll(v);
		System.out.println(v);
		System.out.println();
		v.addElement("salaar");
		v.addElement("mirchi");
		v.addElement("kalki");
		v.addElement("bahubali");

		System.out.println(v);
	
		System.out.println(v.elementAt(0));
		System.out.println(v.elementAt(1));
		System.out.println(v.elementAt(2));
		System.out.println(v.elementAt(3));

		System.out.println();
		
		System.out.println(v.firstElement());

		System.out.println(v.lastElement());
	}

}
