package com.br.MarketCollector.finder.Product.Service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.br.MarketCollector.finder.Product.DTO.CreateProductRequest;
import com.br.MarketCollector.finder.Product.DTO.ProductResponse;
import com.br.MarketCollector.finder.Product.DTO.UpdateProductRequest;
import com.br.MarketCollector.finder.Product.Entity.Product;
import com.br.MarketCollector.finder.Product.Repository.ProductRepository;
import com.br.MarketCollector.finder.exceptions.ProductNotFoundException;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse create(CreateProductRequest request) {
        Product product = new Product();
        updateFields(product, request.name(), request.description(), request.category(), request.imageUrl());
        return convertToDTO(productRepository.save(product));
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public ProductResponse findById(UUID id) {
        return convertToDTO(findEntityById(id));
    }

    public ProductResponse update(UUID id, UpdateProductRequest request) {
        Product product = findEntityById(id);
        updateFields(product, request.name(), request.description(), request.category(), request.imageUrl());
        return convertToDTO(productRepository.save(product));
    }

    public void delete(UUID id) {
        productRepository.delete(findEntityById(id));
    }

    private Product findEntityById(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    private void updateFields(
            Product product,
            String name,
            String description,
            String category,
            String imageUrl) {
        product.setName(name);
        product.setDescription(description);
        product.setCategory(category);
        product.setImageUrl(imageUrl);
    }

    private ProductResponse convertToDTO(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getImageUrl(),
                product.getCreatedAt(),
                product.getUpdatedAt());
    }
}
