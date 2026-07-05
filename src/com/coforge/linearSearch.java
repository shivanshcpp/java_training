package com.coforge;

import java.util.Scanner;

public class linearSearch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.print("Enter Numbers: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter number to be searched: ");
		int num=sc.nextInt();
		int flag=0;
		for(int i=0;i<n;i++) {
			if(arr[i]==num) {
				System.out.println(num + " Found at "+ i);
				flag=1;
				break;
			}
		}
		if(flag==0)
			System.out.println("Number not present in array");

	}

}
