package com.coforge;
import java.util.Scanner;
public class primeArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.print("Enter Numbers: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Prime numbers are: ");
		for(int i=0;i<n;i++){
		    int count=0;
		    for(int j=1;j<=arr[i];j++){
		        if(arr[i]%j==0) {
		            count++;
		        }
		    }
		    if(count==2) {
		        System.out.print(arr[i]+" ");
		    }
		}

	}

}
