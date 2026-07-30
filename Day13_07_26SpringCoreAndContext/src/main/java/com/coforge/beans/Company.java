package com.coforge.beans;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

public class Company {
	private int uid;
	private String cname;
	private String address;
	
	private Programmer programmer;

	public Company() {
		super();
	}

	public Company(int uid, String cname, String address, Programmer programmer) {
		super();
		this.uid = uid;
		this.cname = cname;
		this.address = address;
		this.programmer = programmer;
	}

	@Override
	public String toString() {
		return "Company [uid=" + uid + ", cname=" + cname + ", address=" + address + ", programmer=" + programmer + "]";
	}
	
//	public Company() {
//		super();
//	}
//	public Company(int uid, String cname, String address) {
//		super();
//		this.uid = uid;
//		this.cname = cname;
//		this.address = address;
//	}
//	@Override
//	public String toString() {
//		return "Company [uid=" + uid + ", cname=" + cname + ", address=" + address + "]";
//	}
	
	
	
	
}
