package com.arthuryasak.services.delivery;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

public interface DeliveryService {

    List<DeliveryRequest> getAll();

    DeliveryRequest getById(UUID id);

    void save(DeliveryRequest delivery);

    void deleteAll();

    void deleteById(UUID id);
}
