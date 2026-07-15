package com.coforge.Day07_07_26Prj.Assignment;

import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Assignment2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=====MENU=====");
            System.out.println("1.ClassNotFoundException");
            System.out.println("2.IOException");
            System.out.println("3.InterruptedException");
            System.out.println("4.ParseException");
            System.out.println("5.Exit");
            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
            case 1:
                classNotFoundDemo();
                break;
            case 2:
                ioExceptionDemo();
                break;
            case 3:
                interruptedExceptionDemo();
                break;
            case 4:
                parseExceptionDemo();
                break;
            case 5:
                System.out.println("Program Ended...");
                System.exit(0);
            default:
                System.out.println("Invalid Choice");
            }
        }
    }

    // ClassNotFoundException
    static void classNotFoundDemo() {
        try {
            Class.forName("com.coforge.Student");
        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException Caught");
            System.out.println(e);
        }
    }
    // IOException
    static void ioExceptionDemo() {
        try {
            FileReader fr = new FileReader("Student.txt");
        } catch (IOException e) {
            System.out.println("IOException Caught");
            System.out.println(e);
        }
    }
    //  InterruptedException
    static void interruptedExceptionDemo() {
        try {
            Thread.currentThread().interrupt();
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("InterruptedException Caught");
            System.out.println(e);
        }
    }
    //  ParseException
    static void parseExceptionDemo() {
        try {
            SimpleDateFormat sdf =
                    new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            sdf.parse("35/15/2025");
        } catch (ParseException e) {
            System.out.println("ParseException Caught");
            System.out.println(e);
        }
    }
}