package com.coforge.Day07_07_26Prj.Assignment;
import java.util.Scanner;

public class StudentExceptionMenu {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Student students[] = new Student[5];
        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Generate Student Records");
            System.out.println("2. Display Student Reports");
            System.out.println("3. Arithmetic Exception");
            System.out.println("4. Null Pointer Exception");
            System.out.println("5. Array Index Out Of Bounds");
            System.out.println("6. String Index Out Of Bounds");
            System.out.println("7. Illegal Argument Exception");
            System.out.println("8. Number Format Exception");
            System.out.println("9. Class Casting Exception");
            System.out.println("10. Exit");
            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    generateStudents(students);
                    break;
                case 2:
                    displayStudents(students);
                    break;
                case 3:
                    arithmeticExceptionDemo();
                    break;
                case 4:
                    nullPointerDemo(students);
                    break;
                case 5:
                    arrayIndexDemo();
                    break;
                case 6:
                    stringIndexDemo();
                    break;
                case 7:
                    illegalArgumentDemo();
                    break;
                case 8:
                    numberFormatDemo();
                    break;
                case 9:
                    classCastingDemo();
                    break;
                case 10:
                    System.out.println("Program Ended.");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    static void generateStudents(Student students[]) {
        try {
            for (int i = 0; i < students.length; i++) {
                System.out.println("\nEnter details for Student " + (i + 1));
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("ID: ");
                int id = Integer.parseInt(sc.nextLine());
                int marks[] = new int[3];
                System.out.print("Mark1: ");
                marks[0] = Integer.parseInt(sc.nextLine());
                System.out.print("Mark2: ");
                marks[1] = Integer.parseInt(sc.nextLine());
                System.out.print("Mark3: ");
                marks[2] = Integer.parseInt(sc.nextLine());
                System.out.print("Mobile: ");
                String mobile = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Branch: ");
                String branch = sc.nextLine();
                students[i] = new Student(name, id, marks,mobile, email, branch);
            }
            System.out.println("Students Created Successfully");
        } catch (Exception e) {
            System.out.println("Error:" + e);
        }
    }
    static void displayStudents(Student students[]) {
        for (Student s : students) {
            try {
                s.displayReport();
            } catch (NullPointerException e) {
                System.out.println("Student Record Not Available.");
            }
        }
    }
    // Arithmetic Exception
    static void arithmeticExceptionDemo() {

        try {

        	int sum = 100;
        	int totalSubjects = 0;
        	double avg = sum / totalSubjects;
            System.out.println(avg);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception Caught : " + e);
        }
    }
    // Null Pointer Exception
    static void nullPointerDemo(Student students[]) {
        try {
            Student s = students[4];
            s.displayReport();
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception Caught: " + e);
        }
    }
    // ArrayIndexOutOfBoundsException
    static void arrayIndexDemo() {
        try {
            int marks[] = {80, 90, 85};
            System.out.println(marks[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Caught: " + e);
        }
    }
    // StringIndexOutOfBoundsException
    static void stringIndexDemo() {
        try {
            String branch = "CSE";
            System.out.println(branch.charAt(10));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("String Index Out Of Bounds Caught: " + e);
        }
    }
    //  IllegalArgumentException
    static void illegalArgumentDemo() {
        try {
            Student s = new Student("",-1,new int[]{70, 80, 90},"9999999999","abc@gmail.com","IT");
        } catch (IllegalArgumentException e) {
            System.out.println("Illegal Argument Exception Caught : " + e);
        }
    }
    //  NumberFormatException
    static void numberFormatDemo() {
        try {
            String id = "ABC123";
            int studentId = Integer.parseInt(id);
            System.out.println(studentId);
        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception Caught: " + e);
        }
    }
    // ClassCastException
    static void classCastingDemo() {
        try {
            Object obj = "Java";
            Integer num = (Integer) obj;
            System.out.println(num);
        } catch (ClassCastException e) {
            System.out.println("Class Casting Exception Caught : " + e);
        }
    }
}
