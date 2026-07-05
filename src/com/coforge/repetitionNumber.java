package com.coforge;
import java.util.Scanner;
public class repetitionNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.print("Enter Numbers: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter number to count repetitions: ");
		int num=sc.nextInt();
		int count=0;
		for(int i=0;i<n;i++){
		    if(arr[i]==num) {
		        count++;
		    }
		}
		System.out.println("Repeated "+count+" times");
	}

}
