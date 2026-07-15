package com.coforge.Day07_07_26Prj;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class functionApp {

	public static void main(String[] args) {
		Integer arr[] = {23,25,1,45,69,7,21,2,12,0};
		List<Integer> lst=Arrays.asList(arr);
		Function<Integer, Integer> func=(n)->n*5;
		//System.out.println(func.apply(5));
		for(Integer n:lst)
				System.out.print(n+" ");
		String[] names= {"Ram","Shyam","Mohan"};
		List<String> s=Arrays.asList(names);
		Function<String,String> p=(name)->name.toUpperCase();
		for(String n:s)
			System.out.println(p.apply(n));

	}

}
