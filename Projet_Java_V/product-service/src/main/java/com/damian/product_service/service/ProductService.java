package com.damian.product_service.service;

import com.damian.product_service.repository.ProductRepository;
import com.damian.product_service.entity.Product;
import com.damian.product_service.entity.Category;
import com.damian.product_service.exception.BadRequestException;
import com.damian.product_service.exception.NotFoundException;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final CategoryService categoryService;
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        this.categoryService = categoryService;
        this.productRepository = productRepository;
    }

    public Product create(Product product) {
        Category category = categoryService.findById(product.getCategory().getId());
        product.setCategory(category);

        if (product.getName() == null || product.getName().isEmpty()) {
            throw new BadRequestException("Product name cannot be null or empty");
        }
        if (product.getPrice() <= 0) {
            throw new BadRequestException("Price cannot be negative or zero");
        }
        if (product.getQuantityStock() < 0) {
            throw new BadRequestException("Quantity stock cannot be negative");
        }

        return productRepository.save(product);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    public Product update(Long id, Product product) {
        Product existing = findById(id);

        if (product.getName() == null || product.getName().isEmpty()) {
            throw new BadRequestException("Product name cannot be null or empty");
        }
        if (product.getDescription() == null) {
            throw new BadRequestException("Description cannot be null");
        }
        if (product.getPrice() <= 0) {
            throw new BadRequestException("Price cannot be negative or zero");
        }
        if (product.getQuantityStock() < 0) {
            throw new BadRequestException("Quantity stock cannot be negative");
        }

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setQuantityStock(product.getQuantityStock());

        Category category = categoryService.findById(product.getCategory().getId());
        existing.setCategory(category);

        return productRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        productRepository.deleteById(id);
    }

    public List<Product> findByCategory(Long categoryId) {
        categoryService.findById(categoryId);
        return productRepository.findByCategoryId(categoryId);
    }

    public void decreaseStock(Long productId, int quantity) {
        Product product = findById(productId);

        if (quantity <= 0) {
            throw new BadRequestException("Quantity to decrease must be positive");
        }
        if (product.getQuantityStock() < quantity) {
            throw new BadRequestException("Insufficient stock for product ID: " + productId);
        }

        int newStock = product.getQuantityStock() - quantity;
        product.setQuantityStock(newStock);
        productRepository.save(product);
    }
}
