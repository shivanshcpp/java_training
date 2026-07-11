package com.coforge.day_06_07_26_Prj;

import java.util.Comparator;

public class salaryComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		return (int)(o1.getSalary-o2.getSalary());
	}

}
