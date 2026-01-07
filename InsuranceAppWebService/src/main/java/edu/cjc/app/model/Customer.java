package edu.cjc.app.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Customer {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int customerId;

	    private String customerName;

	    @OneToOne(cascade = CascadeType.ALL)
	    private LocalAddress localAddress;

	    @OneToOne(cascade = CascadeType.ALL)
	    private PermanentAddress permanentAddress;

		public int getCustomerId() {
			return customerId;
		}

		public void setCustomerId(int customerId) {
			this.customerId = customerId;
		}

		public String getCustomerName() {
			return customerName;
		}

		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}

		public LocalAddress getLocalAddress() {
			return localAddress;
		}

		public void setLocalAddress(LocalAddress localAddress) {
			this.localAddress = localAddress;
		}

		public PermanentAddress getPermanentAddress() {
			return permanentAddress;
		}

		public void setPermanentAddress(PermanentAddress permanentAddress) {
			this.permanentAddress = permanentAddress;
		}
	    
}
