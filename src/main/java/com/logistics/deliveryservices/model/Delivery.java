package com.logistics.deliveryservices.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Delivery {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer deliveryId;

    private Integer shipmentId;

    private String trackingId;

    private String customerName;

    private String deliveryAddress;

    private String productName;

    private Integer quantity;

    private String deliveryPartner;

    private String status;

	public Delivery() {
		super();
	}

	public Delivery(Integer deliveryId, Integer shipmentId, String trackingId, String customerName,
			String deliveryAddress, String productName, Integer quantity, String deliveryPartner, String status) {
		super();
		this.deliveryId = deliveryId;
		this.shipmentId = shipmentId;
		this.trackingId = trackingId;
		this.customerName = customerName;
		this.deliveryAddress = deliveryAddress;
		this.productName = productName;
		this.quantity = quantity;
		this.deliveryPartner = deliveryPartner;
		this.status = status;
	}

	public Integer getDeliveryId() {
		return deliveryId;
	}

	public void setDeliveryId(Integer deliveryId) {
		this.deliveryId = deliveryId;
	}

	public Integer getShipmentId() {
		return shipmentId;
	}

	public void setShipmentId(Integer shipmentId) {
		this.shipmentId = shipmentId;
	}

	public String getTrackingId() {
		return trackingId;
	}

	public void setTrackingId(String trackingId) {
		this.trackingId = trackingId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getDeliveryAddress() {
		return deliveryAddress;
	}

	public void setDeliveryAddress(String deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getDeliveryPartner() {
		return deliveryPartner;
	}

	public void setDeliveryPartner(String deliveryPartner) {
		this.deliveryPartner = deliveryPartner;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Delivery [deliveryId=" + deliveryId + ", shipmentId=" + shipmentId + ", trackingId=" + trackingId
				+ ", customerName=" + customerName + ", deliveryAddress=" + deliveryAddress + ", productName="
				+ productName + ", quantity=" + quantity + ", deliveryPartner=" + deliveryPartner + ", status=" + status
				+ "]";
	}
    
    


}
