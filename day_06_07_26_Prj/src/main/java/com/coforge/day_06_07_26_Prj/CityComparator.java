package com.coforge.day_06_07_26_Prj;

import java.util.Comparator;

public class CityComparator implements Comparator<Employee>
{

	@Override
	public int compare(Employee o1, Employee o2) {
		
		return o1.getDept().compareTo(o2.getDept());
	}
}
