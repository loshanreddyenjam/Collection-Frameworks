package weakHashMap;
//using garbage collector to destroy the object
class A {
	A() {
		System.out.println("It execute object creating time");
	}

	@Override
	protected void finalize() {
		System.out.println("destroy the object");
	}
}

public class Test1 {

	public static void main(String[] args) {

		A a = new A();

		a = null;
		System.gc();

	}

}
