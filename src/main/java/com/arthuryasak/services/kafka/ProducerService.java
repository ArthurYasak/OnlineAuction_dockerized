package com.arthuryasak.services.kafka;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final KafkaTemplate<String, DeliveryRequest> kafkaTemplate;

    public void sendMessage(String topic, DeliveryRequest message) {
        kafkaTemplate.send(topic, message);
    }
}
