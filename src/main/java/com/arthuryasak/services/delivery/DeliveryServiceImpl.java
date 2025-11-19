package com.arthuryasak.services.delivery;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Dummy implementation, replace it in real service
 */
@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Override
    public List<DeliveryRequest> getAll() {
        return List.of();
    }

    @Override
    public DeliveryRequest getById(UUID id) {
        return null;
    }

    @Override
    public void save(DeliveryRequest delivery) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void deleteById(UUID id) {

    }
}
