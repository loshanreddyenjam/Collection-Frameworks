package priorityQueue;

import java.util.PriorityQueue;

public class Test1 {

	public static void main(String[] args) {
	PriorityQueue pq=new PriorityQueue();
	pq.add("prabhas");
	pq.add("AA");
	pq.add("Ramcharan");
	pq.add("chiru");
	pq.add("balayya");
	System.out.println(pq);
	pq.add("parabhas");
	System.out.println(pq);
	//pq.add(null);//java.lang.NullPointerException
	//pq.add(10);  //java.lang.ClassCastException
	System.out.println(pq);
	}

}
