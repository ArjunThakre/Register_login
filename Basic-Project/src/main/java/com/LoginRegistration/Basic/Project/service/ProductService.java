package com.LoginRegistration.Basic.Project.service;

import com.LoginRegistration.Basic.Project.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductService {

    Product save(Product product);

    List<Product> getAllUser();

    Product getById(Long id);

    Product updateUser(Long id, Product product);

    void deleteUser(Long id);
}
