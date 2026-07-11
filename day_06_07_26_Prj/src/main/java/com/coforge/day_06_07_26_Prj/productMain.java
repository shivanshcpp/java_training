package com.coforge.day_06_07_26_Prj;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class productMain {

	public static void main(String[] args) {

		TreeSet<Product> productTree = new TreeSet<Product>();

		productTree.add(new Product(101, "Laptop", 65000.00, 10));
		productTree.add(new Product(102, "Mouse", 750.00, 50));
		productTree.add(new Product(103, "Keyboard", 1500.00, 40));
		productTree.add(new Product(104, "Monitor", 12000.00, 15));
		productTree.add(new Product(105, "Printer", 8500.00, 8));
		productTree.add(new Product(106, "Webcam", 2500.00, 20));
		productTree.add(new Product(107, "Headphones", 3000.00, 25));
		productTree.add(new Product(108, "Speaker", 4500.00, 18));
		productTree.add(new Product(109, "Smartphone", 28000.00, 12));
		productTree.add(new Product(110, "Tablet", 22000.00, 10));
		productTree.add(new Product(111, "Power Bank", 1800.00, 35));
		productTree.add(new Product(112, "USB Drive", 900.00, 60));
		productTree.add(new Product(113, "External Hard Disk", 5500.00, 14));
		productTree.add(new Product(114, "SSD", 7000.00, 16));
		productTree.add(new Product(115, "Router", 3200.00, 22));
		productTree.add(new Product(116, "Projector", 35000.00, 5));
		productTree.add(new Product(117, "Graphics Card", 45000.00, 7));
		productTree.add(new Product(118, "RAM 16GB", 4800.00, 30));
		productTree.add(new Product(119, "CPU Cabinet", 5200.00, 11));
		productTree.add(new Product(120, "UPS", 6500.00, 9));

		System.out.println("TreeSet");
		System.out.println(productTree);

		System.out.println("\nSize");
		System.out.println(productTree.size());

		System.out.println("\nIs Empty");
		System.out.println(productTree.isEmpty());

		System.out.println("\nFirst Product");
		System.out.println(productTree.first());

		System.out.println("\nLast Product");
		System.out.println(productTree.last());

		System.out.println("\nContains");
		System.out.println(productTree.contains(new Product(101, "Laptop", 65000.00, 10)));

		System.out.println("\nHigher");
		System.out.println(productTree.higher(new Product(105, "Printer", 8500.00, 8)));

		System.out.println("\nLower");
		System.out.println(productTree.lower(new Product(105, "Printer", 8500.00, 8)));

		System.out.println("\nCeiling");
		System.out.println(productTree.ceiling(new Product(108, "Speaker", 4500.00, 18)));

		System.out.println("\nFloor");
		System.out.println(productTree.floor(new Product(108, "Speaker", 4500.00, 18)));

		System.out.println("\nIterator");
		Iterator<Product> itr = productTree.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("\nDescending Iterator");
		Iterator<Product> itr2 = productTree.descendingIterator();
		while (itr2.hasNext()) {
			System.out.println(itr2.next());
		}

		System.out.println("\nFor Each");
		for (Product p : productTree) {
			System.out.println(p);
		}

		System.out.println("\nDescending Set");
		System.out.println(productTree.descendingSet());

		System.out.println("\nHead Set");
		System.out.println(productTree.headSet(new Product(110, "Tablet", 22000.00, 10)));

		System.out.println("\nTail Set");
		System.out.println(productTree.tailSet(new Product(110, "Tablet", 22000.00, 10)));

		System.out.println("\nSub Set");
		System.out.println(productTree.subSet(
				new Product(105, "Printer", 8500.00, 8),
				new Product(115, "Router", 3200.00, 22)));

		System.out.println("\nPoll First");
		System.out.println(productTree.pollFirst());

		System.out.println(productTree);

		System.out.println("\nPoll Last");
		System.out.println(productTree.pollLast());

		System.out.println(productTree);

		productTree.remove(new Product(108, "Speaker", 4500.00, 18));

		System.out.println("\nAfter Remove");
		System.out.println(productTree);

		TreeSet<Product> newSet = new TreeSet<Product>();

		newSet.add(new Product(201, "Scanner", 6000.00, 6));
		newSet.add(new Product(202, "Microphone", 2500.00, 15));

		productTree.addAll(newSet);

		System.out.println("\nAfter addAll");
		System.out.println(productTree);

		System.out.println("\ncontainsAll");
		System.out.println(productTree.containsAll(newSet));

		productTree.removeAll(newSet);

		System.out.println("\nAfter removeAll");
		System.out.println(productTree);

		List<Product> list = new ArrayList<Product>(productTree);

		System.out.println("\nConverted into List");
		System.out.println(list);

		Object arr[] = productTree.toArray();

		System.out.println("\nUsing toArray");
		for (Object obj : arr) {
			System.out.println(obj);
		}

		TreeSet<Product> copy = new TreeSet<Product>(productTree);

		System.out.println("\nEquals");
		System.out.println(productTree.equals(copy));

		System.out.println("\nHashCode");
		System.out.println(productTree.hashCode());

		copy.clear();

		System.out.println("\nAfter Clear");
		System.out.println(copy);

		System.out.println(copy.isEmpty());

	}

}