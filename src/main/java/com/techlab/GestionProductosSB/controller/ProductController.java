package com.techlab.GestionProductosSB.controller;

import com.techlab.GestionProductosSB.dto.request.product.ProductAddRequest;
import com.techlab.GestionProductosSB.dto.request.product.ProductPatchRequest;
import com.techlab.GestionProductosSB.dto.request.product.ProductUpdateRequest;
import com.techlab.GestionProductosSB.dto.response.product.ProductPatchByIDResponse;
import com.techlab.GestionProductosSB.dto.response.product.ProductResponse;
import com.techlab.GestionProductosSB.dto.response.product.ProductSaveResponse;
import com.techlab.GestionProductosSB.dto.response.product.ProductUpdateByIDResponse;
import com.techlab.GestionProductosSB.mapper.ProductMapper;
import com.techlab.GestionProductosSB.model.Product;
import com.techlab.GestionProductosSB.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
@Tag(name = "Productos", description = "CRUD de Productos")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductMapper productMapper;

    @GetMapping
    public ResponseEntity<List<Product>> findAll(){
        return new ResponseEntity<>(productService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id){
        return new  ResponseEntity<>(productMapper.toProductResponse(productService.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProductSaveResponse> addProduct(@RequestBody ProductAddRequest request){
        Product newProduct = productService.addProduct(request);
        return new ResponseEntity<>(productMapper.toSaveProductResponse(newProduct), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<ProductUpdateByIDResponse> updateProdbyID(@PathVariable Long id, @RequestBody ProductUpdateRequest request){
        Product updateProduct = productService.updateProductbyID(id, request);
        return new ResponseEntity<>(productMapper.toUpdateResponse(updateProduct), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<ProductPatchByIDResponse> patchProdID(@PathVariable Long id, @RequestBody ProductPatchRequest request){
        Product patchProduct = productService.patchProductbyID(id, request);
        return new ResponseEntity<>(productMapper.toPatchResponse(patchProduct), HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<List<Product>> deleteALl(){
        return new ResponseEntity<>(productService.deleteAll(), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<Optional<Product>> deleteProductByID(@PathVariable Long id){
        return new ResponseEntity<>(productService.deleteByID(id), HttpStatus.OK);
    }
}
