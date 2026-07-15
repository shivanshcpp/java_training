package com.coforge.Day07_07_26Prj;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;


public class predicateApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer arr[] = {23,25,1,45,69,7,21,2,12,0};
		List<Integer> lst=Arrays.asList(arr);
		Predicate<Integer> predicate=(n)->n%2==0;
//		int n=45;
		for(Integer n:lst)
			if(predicate.test(n))
				System.out.print(n+" ");
		
		predicate=(n)->n>30;
		for(Integer n:lst)
			if(predicate.test(n))
				System.out.print(n +" ");
		
		String[] names= {"Ram","Shyam","Mohan"};
		List<String> s=Arrays.asList(names);
		Predicate<String> p=(name)->name.charAt(0)=='S';
		for(String n:names)
			if(p.test(n))
				System.out.print(n+" ");
		
	}

}
