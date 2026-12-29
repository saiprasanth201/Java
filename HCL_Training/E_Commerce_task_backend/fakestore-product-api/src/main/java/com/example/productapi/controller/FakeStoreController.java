package com.example.productapi.controller;

import com.example.productapi.dto.ProductResponse;
import com.example.productapi.service.FakeStoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fakestore/products")
public class FakeStoreController {
    private final FakeStoreService service;
    public FakeStoreController(FakeStoreService service) { this.service = service; }
    @GetMapping public ResponseEntity<List<ProductResponse>> getExternalProducts() { return ResponseEntity.ok(service.getExternalProducts()); }
    @GetMapping("/{id}") public ResponseEntity<ProductResponse> getExternalProduct(@PathVariable Long id) { return ResponseEntity.ok(service.getExternalProduct(id)); }
}
