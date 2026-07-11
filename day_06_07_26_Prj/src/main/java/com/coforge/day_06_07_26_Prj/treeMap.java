package com.coforge.day_06_07_26_Prj;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class treeMap {

	public static void main(String[] args) {

		TreeMap<Integer, Product> productMap = new TreeMap<Integer, Product>();

		productMap.put(108, new Product(108, "Speaker", 4500.00, 18));
		productMap.put(109, new Product(109, "Smartphone", 28000.00, 12));
		productMap.put(110, new Product(110, "Tablet", 22000.00, 10));
		productMap.put(101, new Product(101, "Laptop", 65000.00, 10));
		productMap.put(102, new Product(102, "Mouse", 750.00, 50));
		productMap.put(103, new Product(103, "Keyboard", 1500.00, 40));
		productMap.put(104, new Product(104, "Monitor", 12000.00, 15));
		productMap.put(105, new Product(105, "Printer", 8500.00, 8));
		productMap.put(106, new Product(106, "Webcam", 2500.00, 20));
		productMap.put(107, new Product(107, "Headphones", 3000.00, 25));

		System.out.println("TreeMap");
		System.out.println(productMap);

		System.out.println("\nEntry Set");
		for (Entry<Integer, Product> i : productMap.entrySet()) {
			System.out.println(i);
		}

		System.out.println("\nKey Set");
		Set<Integer> keys = productMap.keySet();
		for (Integer k : keys) {
			System.out.println(k);
		}

		System.out.println("\nValues");
		Collection<Product> values = productMap.values();
		for (Product p : values) {
			System.out.println(p);
		}

		System.out.println("\nGet");
		System.out.println(productMap.get(105));

		System.out.println("\nGet Or Default");
		System.out.println(productMap.getOrDefault(120,
				new Product(0, "Not Found", 0.0, 0)));

		System.out.println("\nContains Key");
		System.out.println(productMap.containsKey(103));

		System.out.println("\nContains Value");
		System.out.println(productMap.containsValue(new Product(103, "Keyboard", 1500.00, 40)));

		System.out.println("\nSize");
		System.out.println(productMap.size());

		System.out.println("\nIs Empty");
		System.out.println(productMap.isEmpty());

		System.out.println("\nFirst Entry");
		System.out.println(productMap.firstEntry());

		System.out.println("\nLast Entry");
		System.out.println(productMap.lastEntry());

		System.out.println("\nFirst Key");
		System.out.println(productMap.firstKey());

		System.out.println("\nLast Key");
		System.out.println(productMap.lastKey());

		System.out.println("\nHigher Key");
		System.out.println(productMap.higherKey(105));

		System.out.println("\nLower Key");
		System.out.println(productMap.lowerKey(105));

		System.out.println("\nCeiling Key");
		System.out.println(productMap.ceilingKey(105));

		System.out.println("\nFloor Key");
		System.out.println(productMap.floorKey(105));

		System.out.println("\nHigher Entry");
		System.out.println(productMap.higherEntry(105));

		System.out.println("\nLower Entry");
		System.out.println(productMap.lowerEntry(105));

		System.out.println("\nHead Map");
		System.out.println(productMap.headMap(106));

		System.out.println("\nTail Map");
		System.out.println(productMap.tailMap(106));

		System.out.println("\nSub Map");
		System.out.println(productMap.subMap(103, 108));

		System.out.println("\nDescending Key Set");
		Set<Integer> set = productMap.descendingKeySet();
		for (Integer s : set) {
			System.out.println(s);
		}

		System.out.println("\nDescending Map");
		System.out.println(productMap.descendingMap());

		System.out.println("\nPut If Absent");
		productMap.putIfAbsent(111, new Product(111, "Power Bank", 1800.00, 35));
		System.out.println(productMap);

		System.out.println("\nReplace");
		productMap.replace(111, new Product(111, "Power Bank", 2000.00, 30));
		System.out.println(productMap);

		System.out.println("\nReplace(old,new)");
		productMap.replace(111,
				new Product(111, "Power Bank", 2000.00, 30),
				new Product(111, "Power Bank", 2200.00, 25));
		System.out.println(productMap);

		System.out.println("\nRemove");
		productMap.remove(102);
		System.out.println(productMap);

		System.out.println("\nPoll First Entry");
		System.out.println(productMap.pollFirstEntry());

		System.out.println(productMap);

		System.out.println("\nPoll Last Entry");
		System.out.println(productMap.pollLastEntry());

		System.out.println(productMap);

		TreeMap<Integer, Product> map2 = new TreeMap<Integer, Product>();

		map2.put(201, new Product(201, "Scanner", 6500, 5));
		map2.put(202, new Product(202, "Microphone", 1800, 12));

		System.out.println("\nAdd All");
		productMap.putAll(map2);
		System.out.println(productMap);

		System.out.println("\nEquals");
		System.out.println(productMap.equals(map2));

		System.out.println("\nHashCode");
		System.out.println(productMap.hashCode());

		TreeMap<Integer, Product> copy = new TreeMap<Integer, Product>(productMap);

		System.out.println("\nCopied Map");
		System.out.println(copy);

		System.out.println("\nClear");
		copy.clear();
		System.out.println(copy);

		System.out.println(copy.isEmpty());

	}

}