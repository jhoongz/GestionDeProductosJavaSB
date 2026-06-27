package com.techlab.GestionProductosSB.service;

import com.techlab.GestionProductosSB.dto.request.product.ProductAddRequest;
import com.techlab.GestionProductosSB.dto.request.product.ProductPatchRequest;
import com.techlab.GestionProductosSB.dto.request.product.ProductUpdateRequest;
import com.techlab.GestionProductosSB.exception.ProductNotFoundException;
import com.techlab.GestionProductosSB.mapper.ProductMapper;
import com.techlab.GestionProductosSB.model.Product;
import com.techlab.GestionProductosSB.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    public List<Product> findAll(){
        return productRepository.findAll();
    }

    public Product findById(Long id){
        return productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Producto ID: " + id + " no encontrado"));
    }

    public Product addProduct(ProductAddRequest request) {
        Product newProduct = productMapper.toProduct(request);
        newProduct =  productRepository.save(newProduct);
        return newProduct;
    }

    public Product updateProductbyID(Long id, ProductUpdateRequest request) {
        Product product = productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Producto ID: " + id + " no encontrado"));
        productMapper.updateProduct(product, request);
        return productRepository.save(product);
    }

    public Product patchProductbyID(Long id, ProductPatchRequest request) {
        Product product = productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Producto ID: " + id + " no encontrado"));
        productMapper.patchProduct(product, request);
        return productRepository.save(product);
    }

    public List<Product> deleteAll(){
        productRepository.deleteAll();
        return productRepository.findAll();
    }

    public Optional<Product> deleteByID(Long id) {

        if(!productRepository.existsById(id)){throw new ProductNotFoundException("Product with ID " + id + " not found");}
        productRepository.deleteById(id);
        return Optional.empty();
    }
}
