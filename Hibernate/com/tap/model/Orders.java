package com.tap.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String itemName;
	private int price;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "custid")
	private Customer customer;

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Orders() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Orders(String itemName, int price) {
		super();
		this.itemName = itemName;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Orders [id=" + id + ", itemName=" + itemName + ", price=" + price + ", customer=" + customer + "]";
	}
	
	
}
