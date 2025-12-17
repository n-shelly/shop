package com.sunnastyy.shoponline.mapper;

import com.sunnastyy.shoponline.database.entity.Product;
import com.sunnastyy.shoponline.dto.ProductReadDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductReadMapper implements Mapper<Product, ProductReadDto>{

    @Override
    public ProductReadDto map(Product object) {
        return new ProductReadDto(
                object.getId(),
                object.getName(),
                object.getDescription(),
                object.getPrice()
        );
    }
}
