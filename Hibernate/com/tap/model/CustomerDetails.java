package com.tap.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class CustomerDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cid;
	private String address;
	private String phoneNumber;
	private String email;
	
	@OneToOne(mappedBy = "customerDetails",cascade = CascadeType.ALL)
	private Customer customer;
	
	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public CustomerDetails() {
		super();
	}

	public CustomerDetails(String address, String phoneNumber, String email) {
		super();
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "CustomerDetails [cid=" + cid + ", address=" + address + ", phoneNumber=" + phoneNumber + ", email="
				+ email + " Customer.id=" + customer.getId() + ", Customer.name=" + customer.getName() +"]";
	}
	
	
}
