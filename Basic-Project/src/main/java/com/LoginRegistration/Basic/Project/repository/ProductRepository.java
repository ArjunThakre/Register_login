package com.LoginRegistration.Basic.Project.repository;

import com.LoginRegistration.Basic.Project.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
}
