package com.coforge.day_06_07_26_Prj;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

public class linkedSet {

	public static void main(String[] args) {
		LinkedHashSet<Employee> hset= new LinkedHashSet<>();
		hset.add(new Employee("Rahul Sharma", 101, "Delhi", "IT", 55000));
		System.out.println(hset);
		List<Employee> empList=new ArrayList(hset);
		Collections.sort(empList);
	}

}
