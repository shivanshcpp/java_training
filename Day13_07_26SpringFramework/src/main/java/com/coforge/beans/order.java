package com.coforge.beans;

public class order {
	
	private int orderId;
	private double orderCost;
	private item i;
	
	
	public order() {
		super();
	}
	public order(int orderId, double orderCost, item i) {
		super();
		this.orderId = orderId;
		this.orderCost = orderCost;
		this.i = i;
	}
	@Override
	public String toString() {
		return "order [orderId=" + orderId + ", orderCost=" + orderCost + ", i=" + i + "]";
	}
	
}
