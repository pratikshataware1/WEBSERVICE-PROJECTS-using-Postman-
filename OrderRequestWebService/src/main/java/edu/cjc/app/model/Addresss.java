package edu.cjc.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Addresss {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long adrId;
	private String city;
	private String state;
	private int pincode;
	private String country;
	
	public Long getAdrId() {
		return adrId;
	}
	public void setAdrId(Long adrId) {
		this.adrId = adrId;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	
}
