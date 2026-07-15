package com.coforge.Day07_07_26Prj.Assignment;
import java.util.Scanner;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) {
        super(msg);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class PasswordMismatchException extends Exception {
    public PasswordMismatchException(String msg) {
        super(msg);
    }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String msg) {
        super(msg);
    }
}

class StockOutOfException extends Exception {
    public StockOutOfException(String msg) {
        super(msg);
    }
}

public class Assignment3 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CUSTOM EXCEPTION MENU =====");
            System.out.println("1. Invalid Marks Exception");
            System.out.println("2. Insufficient Balance Exception");
            System.out.println("3. Password Mismatch Exception");
            System.out.println("4. Invalid Email Exception");
            System.out.println("5. Stock Out Of Exception");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
            case 1:
                invalidMarksDemo();
                break;
            case 2:
                insufficientBalanceDemo();
                break;
            case 3:
                passwordMismatchDemo();
                break;
            case 4:
                invalidEmailDemo();
                break;
            case 5:
                stockOutOfDemo();
                break;
            case 6:
                System.out.println("Program Ended");
                System.exit(0);
            default:
                System.out.println("Invalid Choice");
            }
        }
    }
    // Invalid Marks Exception
    static void invalidMarksDemo() {
        try {
            System.out.print("Enter Marks: ");
            int marks = Integer.parseInt(sc.nextLine());
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("Marks should be between 0 and 100");
            }
            System.out.println("Valid Marks: " + marks);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    // Insufficient Balance Exception
    static void insufficientBalanceDemo() {
        try {
            double balance = 5000;
            System.out.print("Enter Withdrawal Amount: ");
            double amount =Double.parseDouble(sc.nextLine());
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient Balance");
            }
            balance -= amount;
            System.out.println("Remaining Balance: "+ balance);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    // Password Mismatch Exception
    static void passwordMismatchDemo() {
        try {
            System.out.print("Enter Password: ");
            String pass1 = sc.nextLine();
            System.out.print("Confirm Password: ");
            String pass2 = sc.nextLine();
            if (!pass1.equals(pass2)) {
                throw new PasswordMismatchException("Passwords Do Not Match");
            }
            System.out.println("Password Matched");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    // Invalid Email Exception
    static void invalidEmailDemo() {
        try {
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            if (!email.contains("@")
                    || !email.contains(".")) {

                throw new InvalidEmailException("Invalid Email Format");
            }
            System.out.println("Valid Email");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    // Stock Out Of Exception
    static void stockOutOfDemo() {
        try {
            int stock = 10;
            System.out.print("Enter Quantity: ");
            int qty =
                    Integer.parseInt(sc.nextLine());
            if (qty > stock) {

                throw new StockOutOfException("Stock Not Available");
            }
            stock -= qty;
            System.out.println("Remaining Stock : "+ stock);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}