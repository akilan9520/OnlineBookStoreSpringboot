package com.example.OnlineBookStore.Repository;


import com.example.OnlineBookStore.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
