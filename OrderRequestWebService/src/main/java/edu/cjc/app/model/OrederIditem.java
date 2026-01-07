package edu.cjc.app.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class OrederIditem {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long orderIditem;
	
	@ManyToOne(cascade = CascadeType.ALL)
	private Product product;
	
	private int quantity;
	private double totalprice;
	
	public Long getOrderIditem() {
		return orderIditem;
	}
	public void setOrderIditem(Long orderIditem) {
		this.orderIditem = orderIditem;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(double totalprice) {
		this.totalprice = totalprice;
	}
	

}
