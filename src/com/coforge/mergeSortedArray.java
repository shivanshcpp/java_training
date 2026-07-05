package com.coforge;
import java.util.Scanner;
import java.util.Scanner;

public class mergeSortedArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size for first Array: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.print("Enter Numbers for first Array: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter size for Second Array: ");
		int n1=sc.nextInt();
		int[] arr1=new int[n1];
		System.out.print("Enter Numbers for Second Array: ");
		for(int i=0;i<n1;i++) {
			arr1[i]=sc.nextInt();
		}
		int c[]=new int[n+n1];
		int i=0,j=0,k=0;
		while(i<n && j<n1){
		    if(arr[i]<arr1[j])
		        c[k++]=arr[i++];
		    else
		        c[k++]=arr1[j++];
		}
		while(i<n)
		    c[k++]=arr[i++];
		while(j<n1)
		    c[k++]=arr1[j++];
		for(int x=0;x<(n+n1);x++)
            System.out.print(c[x]+" ");
	}

}
