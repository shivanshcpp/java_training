package com.coforge.beans;

import java.util.List;

public class Programmer {
	private String name;
	private int id;
	private List<String> skillset;
	
	public void setName(String name) {
		this.name = name;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setSkillset(List<String> skillset) {
		this.skillset = skillset;
	}
	
	@Override
	public String toString() {
		return "Programmer [name=" + name + ", id=" + id + ", skillset=" + skillset + "]";
	}
	
	
}
