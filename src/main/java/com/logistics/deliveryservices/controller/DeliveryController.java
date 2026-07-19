package com.logistics.deliveryservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.deliveryservices.model.Delivery;
import com.logistics.deliveryservices.service.DeliveryService;
import com.logistics.deliveryservices.shipmentdto.ShipmentDto;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

	@Autowired
	private DeliveryService deliveryservice;
	
	@PostMapping("/create")
	public Delivery createDelivery(@RequestBody ShipmentDto dto) {
	 return	deliveryservice.createDelivery(dto);
	}
	
	@GetMapping("/get/{id}")
	public Delivery getDelivery(@PathVariable Integer id) {
		return deliveryservice.getDeliveryById(id);
	}
	
	@GetMapping("/getall")
	public List<Delivery> getListOfDelivery(){
		return deliveryservice.getAllDeliveries();
	}
	
	@PutMapping("/update/{id}")
	public Delivery updateStatus(@PathVariable Integer id, @RequestParam String status) {
		return deliveryservice.updateStatus(id, status);
	}
	
}
