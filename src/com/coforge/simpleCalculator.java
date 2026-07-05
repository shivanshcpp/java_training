package com.coforge;
import java.util.Scanner;
public class simpleCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char ch='Y';
		String op;
		double a,b;
		while(ch=='Y') {
			System.out.print("Enter Number ");
			a=sc.nextDouble();
			System.out.print("Enter Number ");
			b=sc.nextDouble();		
			System.out.print("Enter Operation ");
			op=sc.next();			
			switch(op) {
			case "+":
				System.out.println("OUTPUT :" + (a+b));
				break;
			case "-":
				System.out.println("OUTPUT :"+ (a-b));
			case "*":
				System.out.println("OUTPUT :"+ (a*b));	
				break;
			case "/":
				System.out.println("OUTPUT :"+ (a/b));	
				break;
			default:
				System.out.println("Wrong Operation");
			}
			System.out.print("Do you want to perform another operation? (Y/N): ");
            ch = sc.next().charAt(0);
		}

	}

}
