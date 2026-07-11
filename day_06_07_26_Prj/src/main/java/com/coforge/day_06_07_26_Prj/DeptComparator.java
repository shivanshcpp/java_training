package com.coforge.day_06_07_26_Prj;

import java.util.Comparator;

public class DeptComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		return o1.getDept().compareTo(o2.getDept());
	}
	
	
}
