package com.coforge;

import java.util.Scanner;

public class binarySearch {
	
	public int search(int arr[],int start,int end,int num) {
		while(start<=end) {
			int mid=start+(end-start)/2;
			if(arr[mid]>num) {
				end=mid-1;
			}
			else if(arr[mid]<num) {
				start=mid+1;
			}
			if(arr[mid]==num) {
				return mid;
			}
		}
		
		return -1;
		
	}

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
		int start=0,end=n-1;
		int ans;
		binarySearch bs = new binarySearch();
		ans = bs.search(arr, start, end, num);
		if(ans==-1) {
			System.out.println("Number not present in array");
		}
		else {
			System.out.println(num + " Found at index "+ ans);
		}
		

	}

}
