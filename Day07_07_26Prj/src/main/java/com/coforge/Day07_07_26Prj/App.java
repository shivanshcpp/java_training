package com.coforge.Day07_07_26Prj;



public class App {
	public static void div(int a,int b) {
		if(b==0) {
			throw new ArithmeticException();
		}
		else
			System.out.println(a/b);
	}
    public static void main(String[] args) {
//        int a=78,b=0,c=0;
//        try {
//        c=a/b;
//        }catch(Exception e) {
//        	e.printStackTrace();
//        }
//        System.out.println(c);
    	
//    	int a=78,b=0,c=0;
//        try {
//        c=a/b;
//        }catch(RuntimeException e) {
//        	e.printStackTrace();
//        }
//        System.out.println(c);
    	
//    	int a=78,b=0,c=0;
//        try {
//        c=a/b;
//        }catch(ArithmeticException e) {
//        	e.printStackTrace();
//        }
//        System.out.println(c);
    	
//    	  int a=78,b=0,c=0;
//        try {
//        c=a/b;
//        }
//        catch(ArithmeticException a) {
//        	a.printStackTrace();
//    	System.out.println(a.getMessage());
//    	System.out.println("Exception is "+n);
//        }
//        catch(RuntimeException r) {
//        	r.printStackTrace();
//        }
//        catch(Exception e) {
//        	e.printStackTrace();
//        }
//          System.out.println(c);
//    	  String name=null;
//    	  try {
//    		  System.out.println(name.length());
//    	      System.out.println(name.chatAt(0));
//    	  }
//    	  catch(Exception e){
//    		  e.printStackTrace();
//    	  }
//    	  finally {
//    		  System.out.println("After try catch");
//    	  }
//    	  System.out.println(name);
    	try {
    		 div(5,0);
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	System.out.println("Program Completed");
    	 
    	  
    	
    	  
    }
}
