package com.sunnastyy.shoponline.database.repositories;

import com.sunnastyy.shoponline.database.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface ProductRepository extends JpaRepository<Product, Long>, QuerydslPredicateExecutor<Product>, FilterProductRepository {

}
