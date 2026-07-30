package com.coforge.beans;

import java.util.List;

public class Department {
	private int did;
	private String dname;
	private String loc;
	private List<Employee> emplist;
	
	public void setDid(int did) {
		this.did = did;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public void setEmplist(List<Employee> emplist) {
		this.emplist = emplist;
	}
	@Override
	public String toString() {
		return "Department [did=" + did + ", dname=" + dname + ", loc=" + loc + ", emplist=" + emplist + "]";
	}
	
	
	
}
