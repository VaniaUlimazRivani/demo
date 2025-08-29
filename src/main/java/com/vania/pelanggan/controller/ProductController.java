package com.vania.pelanggan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vania.pelanggan.model.Product;
import com.vania.pelanggan.service.ProductService;

@RestController
@RequestMapping("/api/produk")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProduks() {
        return productService.getAllProduks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProdukById(@PathVariable Long id) {
        Product produk = productService.getProdukById(id);
        return produk != null ? ResponseEntity.ok(produk) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Product createProduk(@RequestBody Product produk) {
        return productService.createProduk(produk);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduk(@PathVariable Long id) {
        productService.deleteProduk(id);
        return ResponseEntity.ok().build();
    }
}
