package com.coforge.beans;

public class Employee {
	private int eid;
	private String ename;
	private double salary;
	private int mobile;
	private String email;
	public void setEid(int eid) {
		this.eid = eid;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public void setMobile(int mobile) {
		this.mobile = mobile;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", salary=" + salary + ", mobile=" + mobile + ", email="
				+ email + "]";
	}
	
	
	
	
}
