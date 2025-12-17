package com.sunnastyy.shoponline.database.repositories;

import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.database.entity.OrderProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import java.util.List;

public interface OrderProductRepository extends JpaRepository<OrderProduct, Long>, QuerydslPredicateExecutor<OrderProduct> {

    @Modifying
    @Query("delete from OrderProduct op " +
            "where op.order in :orders")
    void deleteAllByOrders( List<Order> orders);

    @Modifying
    @Query("delete from OrderProduct op " +
            "where op.order = :order")
    void deleteALlByOrder( Order order);

    @Query("select op from Order o " +
            "join o.orderProducts op " +
            "where not o in (:orders)")
    List<OrderProduct> findAllByNotOrders( List<Order> orders);

    @Query("""
            select a from OrderProduct a 
            where a.id in (:ids)""")
    List<OrderProduct> findAllByIds(List<Long> ids);
}
