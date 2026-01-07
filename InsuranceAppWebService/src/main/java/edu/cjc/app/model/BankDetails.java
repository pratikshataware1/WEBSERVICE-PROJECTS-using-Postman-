package edu.cjc.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BankDetails {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 
	    private int accNo;

	    private String bankName;
	    private String bankAddress;
	    private double balance;
		public int getAccNo() {
			return accNo;
		}
		public void setAccNo(int accNo) {
			this.accNo = accNo;
		}
		public String getBankName() {
			return bankName;
		}
		public void setBankName(String bankName) {
			this.bankName = bankName;
		}
		public String getBankAddress() {
			return bankAddress;
		}
		public void setBankAddress(String bankAddress) {
			this.bankAddress = bankAddress;
		}
		public double getBalance() {
			return balance;
		}
		public void setBalance(double balance) {
			this.balance = balance;
		}
	

}
