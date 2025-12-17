package com.sunnastyy.shoponline.database.repositories;

import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.dto.OrderFilter;

public interface FilterOrderRepository extends FilterRepository<OrderFilter, Order> {
}
