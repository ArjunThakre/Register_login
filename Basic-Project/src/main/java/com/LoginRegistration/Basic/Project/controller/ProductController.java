package com.LoginRegistration.Basic.Project.controller;

import com.LoginRegistration.Basic.Project.entity.Product;
import com.LoginRegistration.Basic.Project.repository.ProductRepository;
import com.LoginRegistration.Basic.Project.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getall")
    public ResponseEntity<List<Product>> getAll(){
        return ResponseEntity.ok(productService.getAllUser());
    }

    @GetMapping("/getproduct/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable long id){
        return ResponseEntity.ok(productService.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<Product> create(@Valid @RequestBody Product product){
        return ResponseEntity.status(201).body(productService.save(product));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @Valid @RequestBody Product product){
        return ResponseEntity.ok(productService.updateUser(id, product));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        productService.deleteUser(id);
        return ResponseEntity.ok("Product Deleted Sucessfully");
    }
}
