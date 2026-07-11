package com.coforge.day_06_07_26_Prj;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class hashmapMain {

	public static void main(String[] args) {
		HashMap<Integer,String> map=new HashMap<Integer,String>();
		map.put(1,"apple");
		map.put(2, "Orange");
		map.put(32, "banana");
		map.put(55, "Watermelon");
		System.out.println(map);
		map.put(2, "Pineapple");
		System.out.println(map);
		map.put(7, "Orange");
		System.out.println(map);
		System.out.println(map.keySet());
		System.out.println(map.values());
		System.out.println(map.entrySet());
		System.out.println(map.get(7));
		System.out.println(map.containsKey(65));
		System.out.println(map.containsValue("Orange"));
		System.out.println(map.getOrDefault(2, "no Fruit"));
		System.out.println(map.getOrDefault(66, "no Fruit"));
		map.put(2, "no Fruit");
		System.out.println(map);
		map.replace(66, "Guava");
		System.out.println(map);
		map.put(78, null);
		//map.put(8, null); Not possible two times null value
		map.put(null, null);
		map.put(null, "AAA"); // Possible
		System.out.println(map.get(null));
		
		Set<Entry<Integer,String>> entries=map.entrySet();
		Iterator<Entry<Integer,String>> itr=entries.iterator();
		while(itr.hasNext())
			System.out.println(itr.next());
		
	}

}
