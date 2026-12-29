package com.example.productapi.service;

import com.example.productapi.dto.*;
import com.example.productapi.entity.Product;
import com.example.productapi.exception.ResourceNotFoundException;
import com.example.productapi.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }
    public ProductResponse create(ProductRequest request) { return toResponse(repository.save(toEntity(request))); }
    @Transactional(readOnly = true)
    public Page<ProductResponse> getAll(int page, int size, String sortBy, String direction) {
        if (page < 0) throw new IllegalArgumentException("Page index must be zero or greater");
        if (size < 1 || size > 100) throw new IllegalArgumentException("Page size must be between 1 and 100");
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::toResponse);
    }
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) { return toResponse(findProduct(id)); }
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = findProduct(id);
        product.setTitle(request.title()); product.setPrice(request.price()); product.setDescription(request.description());
        product.setCategory(request.category()); product.setImage(request.image());
        return toResponse(repository.save(product));
    }
    public void delete(Long id) { repository.delete(findProduct(id)); }
    private Product findProduct(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id)); }
    private Product toEntity(ProductRequest r) { return new Product(r.title(), r.price(), r.description(), r.category(), r.image()); }
    private ProductResponse toResponse(Product p) { return new ProductResponse(p.getId(),p.getTitle(),p.getPrice(),p.getDescription(),p.getCategory(),p.getImage()); }
}
