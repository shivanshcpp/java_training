package com.coforge;
import java.util.Scanner;
public class secondMaxNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.print("Enter Numbers: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int max=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int i=0;i<n;i++){
		    if(arr[i]>max){
		        second=max;
		        max=arr[i];
		    }
		    else if(arr[i]>second && arr[i]!=max){
		        second=arr[i];
		    }
		}
		System.out.println("Second Maximum number is "+second);
	}

}
