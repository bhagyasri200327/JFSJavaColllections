package com.codegnan.collections;
import java.util.PriorityQueue;
public class PriorityQueueEample {

	public static void main(String[] args) {
		//PriorityQueue<Integer> pq=new PriorityQueue<Integer>();// for ascending queue.
		PriorityQueue<Integer> pq=new PriorityQueue<Integer>(new PriorityComparator());
		pq.add(5);
		pq.add(3);
		pq.add(1);
		pq.add(4);
		pq.add(2);
		pq.add(6);
		pq.add(5);
		pq.add(0);
		System.out.println(pq);

	}

}
