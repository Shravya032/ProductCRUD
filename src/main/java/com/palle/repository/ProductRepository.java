package com.palle.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.palle.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{

}
