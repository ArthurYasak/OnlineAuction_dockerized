package com.arthuryasak.services.delivery;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import com.arthuryasak.services.kafka.ProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class KafkaProducerDeliveryService implements DeliveryService {

    private final ProducerService producerService;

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
        producerService.sendMessage("delivery", delivery);
    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void deleteById(UUID id) {

    }
}
