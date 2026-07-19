package com.logistics.deliveryservices.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logistics.deliveryservices.model.Delivery;
import com.logistics.deliveryservices.repository.DeliveryRepository;
import com.logistics.deliveryservices.shipmentdto.ShipmentDto;

@Service
public class DeliveryService {
	
	@Autowired
	private DeliveryRepository deliveryrepository;
	
    public Delivery createDelivery(ShipmentDto dto) {
    	Delivery delivery = new Delivery();
    	  delivery.setShipmentId(dto.getShipmentId());
    	  delivery.setTrackingId(dto.getTrackingId());
    	  delivery.setCustomerName(dto.getCustomerName());
    	  delivery.setDeliveryAddress(dto.getDestinationAddress());
    	  delivery.setProductName(dto.getProductName());
    	  delivery.setQuantity(dto.getQuantity());
    	  
    	  delivery.setDeliveryPartner("Blue Dart");
    	  delivery.setStatus("Out of Delivery");
    	  
    	  return deliveryrepository.save(delivery);
    }
    
    public Delivery getDeliveryById(Integer id) {
    	
    	return deliveryrepository.findById(id).orElse(null);
    }
    
    public List<Delivery> getAllDeliveries(){
    	return deliveryrepository.findAll();
    }
    
    public Delivery updateStatus(Integer id, String status) {
    	Delivery delivery = deliveryrepository.findById(id).orElse(null);
    	
    	if(delivery != null) {
    		
    		delivery.setStatus(status);
    		deliveryrepository.save(delivery);
    	}
    	
    	return delivery;
    }
}
