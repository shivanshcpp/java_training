package com.coforge.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class item {
	private int id;
	private String itemName;
	private double itemCost;
//	public item() {
//		super();
//	}
//	public item(int id, String itemName, double itemCost) {
//		super();
//		this.id = id;
//		this.itemName = itemName;
//		this.itemCost = itemCost;
//	}
	
	@Override
	public String toString() {
		return "item [id=" + id + ", itemName=" + itemName + ", itemCost=" + itemCost + "]";
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public void setItemCost(double itemCost) {
		this.itemCost = itemCost;
	}
	
}
