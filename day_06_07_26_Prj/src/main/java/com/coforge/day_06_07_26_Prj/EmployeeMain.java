package com.coforge.day_06_07_26_Prj;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;

public class EmployeeMain {

	public static void main(String[] args) {
		LinkedList<Employee> employeeList = new LinkedList<Employee>();

		employeeList.add(new Employee("Rahul Sharma", 101, "Delhi", "IT", 55000));
		employeeList.add(new Employee("Priya Singh", 102, "Mumbai", "HR", 48000));
		employeeList.add(new Employee("Amit Verma", 103, "Pune", "Finance", 62000));
		employeeList.add(new Employee("Rohit Kumar", 105, "Hyderabad", "Sales", 50000));
		employeeList.add(new Employee("Sneha Patel", 106, "Ahmedabad", "Marketing", 58000));
		employeeList.add(new Employee("Vikas Yadav", 107, "Lucknow", "HR", 45000));
		employeeList.add(new Employee("Anjali Mehta", 108, "Jaipur", "Finance", 67000));
		employeeList.add(new Employee("Karan Malhotra", 109, "Chandigarh", "IT", 76000));
		employeeList.add(new Employee("Pooja Nair", 110, "Kochi", "Support", 42000));
		employeeList.add(new Employee("Arjun Reddy", 111, "Chennai", "Development", 85000));
		employeeList.add(new Employee("Meera Joshi", 112, "Nagpur", "Testing", 54000));
		employeeList.add(new Employee("Suresh Iyer", 113, "Coimbatore", "Operations", 60000));
		employeeList.add(new Employee("Divya Kapoor", 114, "Noida", "Marketing", 57000));
		employeeList.add(new Employee("Nitin Saxena", 115, "Indore", "Sales", 50000));
		employeeList.add(new Employee("Kavita Mishra", 116, "Bhopal", "Finance", 68000));
		employeeList.add(new Employee("Harsh Agarwal", 117, "Kanpur", "IT", 72000));
		employeeList.add(new Employee("Ritika Jain", 118, "Surat", "HR", 49000));
		employeeList.add(new Employee("Manish Tiwari", 119, "Patna", "Development", 81000));
		employeeList.add(new Employee("Simran Kaur", 120, "Amritsar", "Support", 46000));
		
		for(Employee emp:employeeList) {
			System.out.println(emp);
		}
		Collections.sort(employeeList);
		System.out.println("After Sorting");
		for(Employee emp:employeeList) {
			System.out.println(emp);
		}
		employeeList.sort(new CityComparator());
		System.out.println("After Sorting");
		for(Employee emp:employeeList) {
			System.out.println(emp);
		}
		
		employeeList.sort(new CityComparator().thenComparing(new DeptComparator()));
		System.out.println("After Sorting");
		for(Employee emp:employeeList) {
			System.out.println(emp);
		}
		
	}

}
