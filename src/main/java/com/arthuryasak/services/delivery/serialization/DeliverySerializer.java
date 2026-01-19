package com.arthuryasak.services.delivery.serialization;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class DeliverySerializer implements Serializer<DeliveryRequest> {

    @Setter(onMethod_ = {
            @Autowired,
            @Qualifier("objectMapper")
    })
    private ObjectMapper mapper;

    @Override
    public byte[] serialize(String topic, DeliveryRequest data) {

        return Optional.ofNullable(data).map((d) -> {
                    try {
                        return mapper.writeValueAsBytes(data);
                    } catch (JsonProcessingException e) {
                        throw new SerializationException("An error occurred when serialize DeliveryRequest to byte[]");
                    }
                })
                .orElseGet(() -> {
                    log.warn("Null is received during serialize request.");
                    return null;
                });
    }
}
