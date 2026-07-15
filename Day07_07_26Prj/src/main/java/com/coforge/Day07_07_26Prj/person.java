package com.coforge.Day07_07_26Prj;

public class person {
	private String name;
	private int age;
	private String city;
	public person(String name, int age, String city) {
		super();
		this.name = name;
		this.age = age;
		this.city = city;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public person() {
		super();
	}
	@Override
	public String toString() {
		return "person [name=" + name + ", age=" + age + ", city=" + city + "]";
	}
	
}
