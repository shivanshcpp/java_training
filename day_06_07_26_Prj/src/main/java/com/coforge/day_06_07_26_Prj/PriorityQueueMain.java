package com.coforge.day_06_07_26_Prj;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueMain {

	public static void main(String[] args) {

		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();

		pq.add(87);
		pq.add(76);
		pq.add(34);
		pq.add(25);
		pq.add(88);
		pq.add(9);
		pq.add(34);
		pq.add(25);

		System.out.println("Priority Queue");
		System.out.println(pq);

		System.out.println("\nadd()");
		pq.add(50);
		System.out.println(pq);

		System.out.println("\noffer()");
		pq.offer(10);
		System.out.println(pq);

		System.out.println("\npeek()");
		System.out.println(pq.peek());

		System.out.println("\nelement()");
		System.out.println(pq.element());

		System.out.println("\npoll()");
		System.out.println(pq.poll());
		System.out.println(pq);

		System.out.println("\nremove()");
		System.out.println(pq.remove());
		System.out.println(pq);

		System.out.println("\ncontains()");
		System.out.println(pq.contains(76));

		System.out.println("\nsize()");
		System.out.println(pq.size());

		System.out.println("\nisEmpty()");
		System.out.println(pq.isEmpty());

		System.out.println("\nIterator");
		Iterator<Integer> itr = pq.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("\nFor Each");
		for (Integer i : pq) {
			System.out.println(i);
		}

		System.out.println("\ntoArray()");
		Object arr[] = pq.toArray();
		for (Object obj : arr) {
			System.out.println(obj);
		}

		PriorityQueue<Integer> pq2 = new PriorityQueue<Integer>();
		pq2.add(100);
		pq2.add(200);
		pq2.add(300);

		System.out.println("\naddAll()");
		pq.addAll(pq2);
		System.out.println(pq);

		System.out.println("\ncontainsAll()");
		System.out.println(pq.containsAll(pq2));

		System.out.println("\nremove(Object)");
		pq.remove(100);
		System.out.println(pq);

		System.out.println("\nclear()");
		pq2.clear();
		System.out.println(pq2);

		System.out.println("Is Empty : " + pq2.isEmpty());

		//  ArrayDeque 

		ArrayDeque<Integer> ad = new ArrayDeque<Integer>();
		ad.add(89);
		ad.add(67);
		ad.addFirst(45);
		ad.addLast(34);
		ad.offerFirst(67);
		ad.offerLast(100);

		System.out.println("\n\nArrayDeque");
		System.out.println(ad);

		System.out.println("\ngetFirst()");
		System.out.println(ad.getFirst());

		System.out.println("\ngetLast()");
		System.out.println(ad.getLast());

		System.out.println("\npeek()");
		System.out.println(ad.peek());

		System.out.println("\npeekFirst()");
		System.out.println(ad.peekFirst());

		System.out.println("\npeekLast()");
		System.out.println(ad.peekLast());

		System.out.println("\npoll()");
		System.out.println(ad.poll());
		System.out.println(ad);

		System.out.println("\npollFirst()");
		System.out.println(ad.pollFirst());
		System.out.println(ad);

		System.out.println("\npollLast()");
		System.out.println(ad.pollLast());
		System.out.println(ad);

		ad.offerFirst(10);
		ad.offerLast(20);

		System.out.println("\nAfter offerFirst and offerLast");
		System.out.println(ad);

		System.out.println("\nremoveFirst()");
		System.out.println(ad.removeFirst());
		System.out.println(ad);

		System.out.println("\nremoveLast()");
		System.out.println(ad.removeLast());
		System.out.println(ad);

		ad.addFirst(99);
		ad.addLast(111);

		System.out.println("\nAfter addFirst and addLast");
		System.out.println(ad);

		System.out.println("\ncontains()");
		System.out.println(ad.contains(67));

		System.out.println("\nsize()");
		System.out.println(ad.size());

		System.out.println("\nisEmpty()");
		System.out.println(ad.isEmpty());

		System.out.println("\nIterator");
		Iterator<Integer> itr2 = ad.iterator();
		while (itr2.hasNext()) {
			System.out.println(itr2.next());
		}

		System.out.println("\nDescending Iterator");
		Iterator<Integer> itr3 = ad.descendingIterator();
		while (itr3.hasNext()) {
			System.out.println(itr3.next());
		}

		System.out.println("\nFor Each");
		for (Integer i : ad) {
			System.out.println(i);
		}

		System.out.println("\ntoArray()");
		Object arr2[] = ad.toArray();
		for (Object obj : arr2) {
			System.out.println(obj);
		}

		ArrayDeque<Integer> ad2 = new ArrayDeque<Integer>();
		ad2.add(500);
		ad2.add(600);

		System.out.println("\naddAll()");
		ad.addAll(ad2);
		System.out.println(ad);

		System.out.println("\ncontainsAll()");
		System.out.println(ad.containsAll(ad2));

		System.out.println("\nremove(Object)");
		ad.remove(500);
		System.out.println(ad);

		System.out.println("\nclear()");
		ad2.clear();
		System.out.println(ad2);

		System.out.println("Is Empty : " + ad2.isEmpty());

	}

}