package com.coforge;

import java.util.Scanner;

public class matrixOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();
        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] result = new int[r][c];
        System.out.println("Enter First Matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Second Matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        char choice;
        do {
        System.out.println("\n1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Exit");
        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();
        switch(ch) {
        case 1:
            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {
                    result[i][j] = a[i][j] + b[i][j];
                }
            }
            System.out.println("Addition of Matrices:");
            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
            break;
        case 2:
            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {
                    result[i][j] = a[i][j] - b[i][j];
                }
            }
            System.out.println("Subtraction of Matrices:");

            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
            break;
        case 3:
            if(c != r) {
                System.out.println("Matrix multiplication is not possible.");
                break;
            }
            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {

                    result[i][j] = 0;

                    for(int k = 0; k < c; k++) {
                        result[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
            System.out.println("Multiplication of Matrices:");
            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
            break;
        default:
            System.out.println("Invalid Choice");
        }
        if(ch == 4)
            break;
        System.out.print("\nDo you want to perform another operation (Y/N): ");
        choice = sc.next().charAt(0);
    } while(choice == 'Y' || choice == 'y');

    }
}