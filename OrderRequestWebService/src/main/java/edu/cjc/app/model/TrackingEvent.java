package edu.cjc.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TrackingEvent {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long trackid;
	private String message;
	private String location;
	public Long getTrackid() {
		return trackid;
	}
	public void setTrackid(Long trackid) {
		this.trackid = trackid;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	

}
