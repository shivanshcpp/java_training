package com.coforge.day_06_07_26_Prj;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class vectorMain {

	public static void main(String[] args) {

		Vector<Integer> vector = new Vector<Integer>();

		for (int i = 1; i <= 10; i++) {
			vector.add(i);
		}

		System.out.println("Vector");
		System.out.println(vector);

		System.out.println("\nCapacity");
		System.out.println(vector.capacity());

		vector.add(11);

		System.out.println("\nCapacity After Adding One More Element");
		System.out.println(vector.capacity());

		System.out.println("\nadd()");
		vector.add(100);
		System.out.println(vector);

		System.out.println("\nadd(index,element)");
		vector.add(2, 500);
		System.out.println(vector);

		System.out.println("\naddElement()");
		vector.addElement(700);
		System.out.println(vector);

		System.out.println("\nfirstElement()");
		System.out.println(vector.firstElement());

		System.out.println("\nlastElement()");
		System.out.println(vector.lastElement());

		System.out.println("\nget()");
		System.out.println(vector.get(3));

		System.out.println("\nset()");
		vector.set(3, 999);
		System.out.println(vector);

		System.out.println("\ncontains()");
		System.out.println(vector.contains(100));

		System.out.println("\nindexOf()");
		System.out.println(vector.indexOf(100));

		System.out.println("\nlastIndexOf()");
		System.out.println(vector.lastIndexOf(100));

		System.out.println("\nsize()");
		System.out.println(vector.size());

		System.out.println("\nisEmpty()");
		System.out.println(vector.isEmpty());

		System.out.println("\nEnumeration");
		Enumeration<Integer> enumeration = vector.elements();

		while (enumeration.hasMoreElements()) {
			System.out.println(enumeration.nextElement());
		}

		System.out.println("\nIterator");
		Iterator<Integer> itr = vector.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("\nFor Each");
		for (Integer i : vector) {
			System.out.println(i);
		}

		System.out.println("\ntoArray()");
		Object arr[] = vector.toArray();

		for (Object obj : arr) {
			System.out.println(obj);
		}

		Vector<Integer> vector2 = new Vector<Integer>();

		vector2.add(200);
		vector2.add(300);
		vector2.add(400);

		System.out.println("\naddAll()");
		vector.addAll(vector2);
		System.out.println(vector);

		System.out.println("\ncontainsAll()");
		System.out.println(vector.containsAll(vector2));

		System.out.println("\nremove(Object)");
		vector.remove(Integer.valueOf(300));
		System.out.println(vector);

		System.out.println("\nremove(index)");
		vector.remove(0);
		System.out.println(vector);

		System.out.println("\nremoveElement()");
		vector.removeElement(400);
		System.out.println(vector);

		System.out.println("\nremoveElementAt()");
		vector.removeElementAt(1);
		System.out.println(vector);

		System.out.println("\nclone()");
		Vector<Integer> copy = (Vector<Integer>) vector.clone();
		System.out.println(copy);

		System.out.println("\nequals()");
		System.out.println(vector.equals(copy));

		System.out.println("\nhashCode()");
		System.out.println(vector.hashCode());

		System.out.println("\nclear()");
		copy.clear();
		System.out.println(copy);

		System.out.println("\nAfter Clear");
		System.out.println(copy.isEmpty());

	}
}