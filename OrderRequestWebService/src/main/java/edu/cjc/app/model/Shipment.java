package edu.cjc.app.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Shipment {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long shipmentId;
	private String shipmentName;
	private String trackingNumber;
	
	@OneToMany(cascade = CascadeType.ALL)
	List<TrackingEvent>trackingevent;

	public Long getShipmentId() {
		return shipmentId;
	}

	public void setShipmentId(Long shipmentId) {
		this.shipmentId = shipmentId;
	}

	public String getShipmentName() {
		return shipmentName;
	}

	public void setShipmentName(String shipmentName) {
		this.shipmentName = shipmentName;
	}

	public String getTrackingNumber() {
		return trackingNumber;
	}

	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}

	public List<TrackingEvent> getTrackingevent() {
		return trackingevent;
	}

	public void setTrackingevent(List<TrackingEvent> trackingevent) {
		this.trackingevent = trackingevent;
	}
	

}
