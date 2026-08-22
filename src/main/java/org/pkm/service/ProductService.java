package org.pkm.service;

import org.pkm.entity.Product;
import org.pkm.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(String name, String description, BigDecimal price) {
        Product product = new Product(name, description, price);
        return repository.save(product);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    public Product update(Long id, String name, String description, BigDecimal price) {
        Product product = findById(id);
        if (name != null) {
            product.setName(name);
        }
        if (description != null) {
            product.setDescription(description);
        }
        if (price != null) {
            product.setPrice(price);
        }
        return repository.save(product);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
