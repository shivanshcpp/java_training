package com.coforge.Day07_07_26Prj;

public class calculatorApp implements CalculatorInterface{
	public int add(int a,int b) {
		return a+b;
	}
//	public int sub(int a,int b) {
//		return a-b;
//	}
//	public int mul(int a,int b) {
//		return a*b;
//	}
//	public int div(int a,int b) {
//		return a/b;
//	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CalculatorInterface c=new calculatorApp();
		System.out.println(c.add(5, 6));
		
		

	}

}
