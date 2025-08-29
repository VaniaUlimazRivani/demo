package com.vania.pelanggan.service;

import com.vania.pelanggan.model.Product;
import com.vania.pelanggan.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Sesuai dengan controller
    public List<Product> getAllProduks() {
        return productRepository.findAll();
    }

    public Product getProdukById(Long id) {
        Optional<Product> produk = productRepository.findById(id);
        return produk.orElse(null);
    }

    public Product createProduk(Product produk) {
        return productRepository.save(produk);
    }

    public void deleteProduk(Long id) {
        productRepository.deleteById(id);
    }
}