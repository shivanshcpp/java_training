package com.coforge;
import java.util.Scanner;

public class removeDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter Numbers: ");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = 0; 
        for(int i = 0; i < n; i++) {
            boolean flag = false;
            for(int j = 0; j < k; j++) {
                if(arr[i] == arr[j]) {
                    flag = true;
                    break;
                }
            }
            if(!flag) {
                arr[k] = arr[i];
                k++;
            }
        }
        System.out.print("Array after removing duplicates: ");
        for(int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}