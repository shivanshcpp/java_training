package com.coforge;

import java.util.Scanner;

public class even {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.print("Enter Numbers: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Even Numbers are: ");
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				System.out.print(arr[i]+ " ");
			}
		}
	}
}
