package com.tap.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	
	
	
	@JoinColumn(name = "cid")
	@OneToOne(cascade = CascadeType.ALL)
	private CustomerDetails customerDetails; 
	                                           
	
	@OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
	private List<Orders> orders;
	
	
	public List<Orders> getOrders() {
		return orders;
	}

	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}

	public CustomerDetails getCustomerDetails() {
		return customerDetails;
	}

	public void setCustomerDetails(CustomerDetails customerDetails) {
		this.customerDetails = customerDetails;
	}

	public Customer() {
		super();
	}

	public Customer(String name) {
		super();
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

//	@Override
//	public String toString() {
//		return "Customer [id=" + id + ", name=" + name + "]";   here we take all deatils
//	}
	
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", customerDetails=" + customerDetails + "]";
	}
	
}
