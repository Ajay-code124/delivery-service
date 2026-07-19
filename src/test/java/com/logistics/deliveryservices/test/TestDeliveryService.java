package com.logistics.deliveryservices.test;

import com.logistics.deliveryservices.model.Delivery;
import com.logistics.deliveryservices.repository.DeliveryRepository;
import com.logistics.deliveryservices.service.DeliveryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TestDeliveryService {
    @Mock
    private DeliveryRepository deliveryrepository;
    @InjectMocks
    private DeliveryService deliveryservice;
    @Test
    public void DeliveryServiceMethod_Test(){
        Delivery d = new Delivery();
        d.setDeliveryId(1);
        d.setTrackingId("TRK1001");
        d.setCustomerName("Abilash");
        when(deliveryrepository.findById(1)).thenReturn(Optional.of(d));

     Delivery result =   deliveryservice.getDeliveryById(1);
     assertNotNull(result);
     assertEquals(1, result.getDeliveryId());
     assertEquals("TRK1001", result.getTrackingId());
     assertEquals("Abilash", result.getCustomerName());
    }
}
