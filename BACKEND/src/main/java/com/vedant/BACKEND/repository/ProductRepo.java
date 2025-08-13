package com.vedant.BACKEND.repository;

import com.vedant.BACKEND.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Integer> {  //Integer because id is primary key
}
