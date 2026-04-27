package com.example.sample_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sample_crud.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {

}
