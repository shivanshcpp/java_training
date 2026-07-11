package com.coforge.day_06_07_26_Prj;

import java.util.HashSet;
import java.util.Iterator;

public class setsMain {

	public static void main(String[] args) {

		HashSet<Integer> hset = new HashSet<Integer>();

		hset.add(67);
		hset.add(67);
		hset.add(1);
		hset.add(7);
		hset.add(99);
		hset.add(121);
//		hset.add(null);

		System.out.println("HashSet");
		System.out.println(hset);

		HashSet<Integer> hset1 = new HashSet<Integer>();

		hset1.add(47);
		hset1.add(25);
		hset1.add(1);
		hset1.add(5);
		hset1.add(99);

		System.out.println("\nSecond HashSet");
		System.out.println(hset1);

		System.out.println("\nSize");
		System.out.println(hset.size());

		System.out.println("\nContains");
		System.out.println(hset.contains(99));

		System.out.println("\nIs Empty");
		System.out.println(hset.isEmpty());

		System.out.println("\nIterator");
		Iterator<Integer> itr = hset.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("\nFor Each");
		for (Integer i : hset) {
			System.out.println(i);
		}

		System.out.println("\naddAll()");
		HashSet<Integer> hset2 = new HashSet<Integer>();
		hset2.add(500);
		hset2.add(600);

		hset.addAll(hset2);
		System.out.println(hset);

		System.out.println("\ncontainsAll()");
		System.out.println(hset.containsAll(hset2));

		System.out.println("\nremove()");
		hset.remove(500);
		System.out.println(hset);

		System.out.println("\nremoveAll()");
		hset.removeAll(hset2);
		System.out.println(hset);

		System.out.println("\nretainAll()");
		hset.retainAll(hset1);
		System.out.println(hset);

		System.out.println("\ntoArray()");
		Object obj[] = hset.toArray();

		for (Object i : obj) {
			System.out.print(i + " ");
		}

		System.out.println();

		System.out.println("\ntoArray(T[])");
		Integer arr[] = hset.toArray(new Integer[0]);

		for (Integer i : arr) {
			System.out.print(i + " ");
		}

		System.out.println();

		System.out.println("\nclone()");
		HashSet<Integer> hset3 = (HashSet<Integer>) hset.clone();
		System.out.println(hset3);

		System.out.println("\nequals()");
		System.out.println(hset.equals(hset3));

		System.out.println("\nhashCode()");
		System.out.println(hset.hashCode());

		System.out.println("\nclear()");
		hset3.clear();
		System.out.println(hset3);

		System.out.println("\nAfter Clear Is Empty");
		System.out.println(hset3.isEmpty());

	}

}