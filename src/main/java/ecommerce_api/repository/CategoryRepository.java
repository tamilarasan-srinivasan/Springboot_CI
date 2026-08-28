package ecommerce_api.repository;

//package com.ecommerce.ecommerceapi.repository;
import ecommerce_api.entity.Category;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {

}