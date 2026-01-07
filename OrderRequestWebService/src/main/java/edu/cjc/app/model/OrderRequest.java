package edu.cjc.app.model;


import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class OrderRequest {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long orderId;
	private String currentStatus;
	
	@OneToOne(cascade =CascadeType.ALL)
	private Customer customer;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<OrederIditem> orderItems;


	
	@OneToOne(cascade = CascadeType.ALL)
	private Payment payment;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Shipment shipment;

	
	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	
	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public Shipment getShipment() {
		return shipment;
	}

	public void setShipment(Shipment shipment) {
		this.shipment = shipment;
	}

	public List<OrederIditem> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrederIditem> orderItems) {
		this.orderItems = orderItems;
	}

	
	
	

}
