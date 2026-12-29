package com.example.productapi.service;

import com.example.productapi.dto.ProductResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import java.math.BigDecimal;
import java.util.*;

@Service
public class FakeStoreService {
    private final RestClient client = RestClient.builder().baseUrl("https://fakestoreapi.com").build();
    public List<ProductResponse> getExternalProducts() {
        try {
            FakeStoreProduct[] products = client.get().uri("/products").retrieve().body(FakeStoreProduct[].class);
            if (products == null) return List.of();
            return Arrays.stream(products).map(p -> new ProductResponse(p.id(), p.title(), p.price(), p.description(), p.category(), p.image())).toList();
        } catch (RestClientException ex) { throw new IllegalStateException("FakeStore API is currently unavailable", ex); }
    }
    public ProductResponse getExternalProduct(Long id) {
        try {
            FakeStoreProduct p = client.get().uri("/products/{id}", id).retrieve().body(FakeStoreProduct.class);
            if (p == null || p.id() == null) throw new com.example.productapi.exception.ResourceNotFoundException("FakeStore product not found with id: " + id);
            return new ProductResponse(p.id(),p.title(),p.price(),p.description(),p.category(),p.image());
        } catch (org.springframework.web.client.HttpClientErrorException.NotFound ex) {
            throw new com.example.productapi.exception.ResourceNotFoundException("FakeStore product not found with id: " + id);
        } catch (RestClientException ex) { throw new IllegalStateException("FakeStore API is currently unavailable", ex); }
    }
    private record FakeStoreProduct(Long id, String title, BigDecimal price, String description, String category, String image) {}
}
