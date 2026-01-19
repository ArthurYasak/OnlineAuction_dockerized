package com.arthuryasak.services.delivery.serialization;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Deserializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.support.serializer.DeserializationException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Optional;

@Service
@Slf4j
public class DeliveryDeserializer implements Deserializer<DeliveryRequest> {

    @Setter(onMethod_ = {
            @Autowired,
            @Qualifier("objectMapper")
    })
    private ObjectMapper mapper;

    @Override
    public DeliveryRequest deserialize(String topic, byte[] data) {

        return Optional.ofNullable(data).map(d -> {
                    try {
                        return mapper.readValue(d, DeliveryRequest.class);
                    } catch (IOException e) {
                        throw new DeserializationException(
                                "An error occurred when deserialize byte[] to DeliveryRequest.", d, false, e.getCause());
                    }
                })
                .orElseGet(() -> {
                    log.warn("Null is received during deserialize request.");

                    return null;
                });
    }
}
