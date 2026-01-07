package edu.cjc.app.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Student {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private String name;
	    private String email;
	    private String mobile;
	    private String course;
	    private String batch;
	    private String batchMode;
	    private String batchnumber;
	    private double feesPaid;
	    private String paymentStatus;
	    private String address;

	    // One-to-One mapping
	    @OneToOne(cascade = CascadeType.ALL)
	    private Login login;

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

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public String getCourse() {
			return course;
		}

		public void setCourse(String course) {
			this.course = course;
		}

		public String getBatch() {
			return batch;
		}

		public void setBatch(String batch) {
			this.batch = batch;
		}

		public String getBatchMode() {
			return batchMode;
		}

		public void setBatchMode(String batchMode) {
			this.batchMode = batchMode;
		}

		public String getBatchnumber() {
			return batchnumber;
		}

		public void setBatchnumber(String batchnumber) {
			this.batchnumber = batchnumber;
		}

		public double getFeesPaid() {
			return feesPaid;
		}

		public void setFeesPaid(double feesPaid) {
			this.feesPaid = feesPaid;
		}

		public String getPaymentStatus() {
			return paymentStatus;
		}

		public void setPaymentStatus(String paymentStatus) {
			this.paymentStatus = paymentStatus;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public Login getLogin() {
			return login;
		}

		public void setLogin(Login login) {
			this.login = login;
		}
	    
	    
}
