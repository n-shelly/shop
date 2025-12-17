package com.sunnastyy.shoponline.database.repositories;

import com.sunnastyy.shoponline.database.entity.Product;
import com.sunnastyy.shoponline.database.entity.QProduct;
import com.sunnastyy.shoponline.dto.ProductFilter;
import com.sunnastyy.shoponline.http.predicates.QPredicate;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;

import jakarta.persistence.EntityManager;
import java.util.Optional;

@RequiredArgsConstructor
public class FilterProductRepositoryImpl implements FilterProductRepository {

    private final EntityManager entityManager;

    @Override
    public Optional<Product> findByFilter(ProductFilter filter) {
        return Optional.ofNullable(filterQuery(filter).fetchFirst());
    }

    private JPAQuery<Product> filterQuery(ProductFilter filter) {
        return new JPAQuery<Product>(entityManager)
                .select(QProduct.product)
                .from(QProduct.product)
                .where(buildPredicate(filter));
    }

    public static Predicate buildPredicate(ProductFilter filter) {
        return QPredicate.builder()
                .add(filter.name(),         QProduct.product.name::containsIgnoreCase)
                .add(filter.description(),  QProduct.product.description::containsIgnoreCase)
                .add(filter.minPrice(),     QProduct.product.price::goe)
                .add(filter.maxPrice(),     QProduct.product.price::loe)
                .buildAnd();
    }
}
