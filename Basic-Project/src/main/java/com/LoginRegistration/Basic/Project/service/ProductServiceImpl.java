package com.LoginRegistration.Basic.Project.service;

import com.LoginRegistration.Basic.Project.entity.Product;
import com.LoginRegistration.Basic.Project.exception.ResourceNotFoundException;
import com.LoginRegistration.Basic.Project.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    ProductRepository productRepository;

    @Override
    public Product save(Product product) {
        return productRepository.save(product) ;
    }

    @Override
    public List<Product> getAllUser() {
        return productRepository.findAll();
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not Found With id:"+id));
    }

    @Override
    public Product updateUser(Long id, Product product) {
        Product existing = productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Cannot update Product not found"));
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        return productRepository.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
       if (!productRepository.existsById(id)){
           throw new  ResourceNotFoundException("Cannot delete. Product not found with id: "+id);
       }
       productRepository.deleteById(id);
    }
}
