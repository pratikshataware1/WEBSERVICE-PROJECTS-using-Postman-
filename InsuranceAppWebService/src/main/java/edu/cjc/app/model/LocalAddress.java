package edu.cjc.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LocalAddress {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int lid;

	    private String streetName;
	    private String tehsil;
	    private String districtName;
	    private int pincode;
		public int getLid() {
			return lid;
		}
		public void setLid(int lid) {
			this.lid = lid;
		}
		public String getStreetName() {
			return streetName;
		}
		public void setStreetName(String streetName) {
			this.streetName = streetName;
		}
		public String getTehsil() {
			return tehsil;
		}
		public void setTehsil(String tehsil) {
			this.tehsil = tehsil;
		}
		public String getDistrictName() {
			return districtName;
		}
		public void setDistrictName(String districtName) {
			this.districtName = districtName;
		}
		public int getPincode() {
			return pincode;
		}
		public void setPincode(int pincode) {
			this.pincode = pincode;
		}
	    
	    

}
