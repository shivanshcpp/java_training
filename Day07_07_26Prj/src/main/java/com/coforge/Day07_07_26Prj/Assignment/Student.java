package com.coforge.Day07_07_26Prj.Assignment;

public class Student {
    private String name;
    private int id;
    private int[] marks;
    private String mobile;
    private String email;
    private String branch;
    public Student(String name, int id, int[] marks,String mobile, String email, String branch) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid Student ID");
        }
        this.name = name;
        this.id = id;
        this.marks = marks;
        this.mobile = mobile;
        this.email = email;
        this.branch = branch;
    }
    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }
    public void displayReport() {
        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Name   : " + name);
        System.out.println("ID     : " + id);
        System.out.println("Branch : " + branch);
        System.out.println("Mobile : " + mobile);
        System.out.println("Email  : " + email);
        System.out.print("Marks  : ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println("\nAverage : " + calculateAverage());
        if (calculateAverage() >= 80) {
            System.out.println("Grade   : A");
        } else if (calculateAverage() >= 60) {
            System.out.println("Grade   : B");
        } else if (calculateAverage() >= 40) {
            System.out.println("Grade   : C");
        } else {
            System.out.println("Grade   : Fail");
        }
    }

    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public int[] getMarks() {
        return marks;
    }
    public String getMobile() {
        return mobile;
    }
    public String getEmail() {
        return email;
    }
    public String getBranch() {
        return branch;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setMarks(int[] marks) {
        this.marks = marks;
    }
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
    
    @Override
    public String toString() {
        return "Student [name=" + name +
                ", id=" + id +
                ", mobile=" + mobile +
                ", email=" + email +
                ", branch=" + branch + "]";
    }
}