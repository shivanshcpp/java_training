package com.coforge.Day07_07_26Prj;

public class customException {

	public static void main(String[] args) throws AgeNotSufficientException {
		// TODO Auto-generated method stub
		person p=new person("Shivansh",23,"Pune");
		if(p.getAge()<18) {
			throw new AgeNotSufficientException("Person age is not sufficient");
		}
		else {
			System.out.println("Person can Vote");
		}
	}

}
