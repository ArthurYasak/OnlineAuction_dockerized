package com.arthuryasak.services.delivery;

import com.arthuryasak.services.delivery.data.DeliveryRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WebClientDeliveryService implements DeliveryService {

    private final WebClient webClient;


    @Override
    public List<DeliveryRequest> getAll() {
        return List.of();
    }

    @Override
    public DeliveryRequest getById(UUID id) {
        return null;
    }


    public void save(DeliveryRequest request) {
        webClient.post()
                .uri("/delivery")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(DeliveryRequest.class)
                .block();

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void deleteById(UUID id) {

    }
}
