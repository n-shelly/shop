package com.sunnastyy.shoponline.database.repositories;

import com.querydsl.jpa.JPQLQuery;
import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.database.entity.QOrder;
import com.sunnastyy.shoponline.database.entity.QOrderProduct;
import com.sunnastyy.shoponline.database.entity.QProduct;
import com.sunnastyy.shoponline.database.entity.QUser;
import com.sunnastyy.shoponline.database.entity.fields.Status;
import com.sunnastyy.shoponline.dto.OrderFilter;
import com.sunnastyy.shoponline.http.predicates.QPredicate;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.JPAExpressions;
import lombok.RequiredArgsConstructor;

import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.Optional;

@RequiredArgsConstructor
public class FilterOrderRepositoryImpl implements FilterOrderRepository {

    private static final QOrder ORDER = QOrder.order;
    private static final QOrderProduct ORDER_PRODUCT = QOrderProduct.orderProduct;
    private static final QProduct PRODUCT = QProduct.product;

    private final EntityManager entityManager;

    @Override
    public Optional<Order> findByFilter(OrderFilter filter) {
        return Optional.ofNullable(filterQuery(filter).fetchFirst());
    }

    private JPAQuery<Order> filterQuery(OrderFilter filter) {
        return new JPAQuery<Order>(entityManager)
                .select(ORDER)
                .from(ORDER)
                .join(ORDER.orderProducts, ORDER_PRODUCT)
                .join(ORDER_PRODUCT.product, QProduct.product)
                .join(ORDER.user, QUser.user)
                .where(buildPredicate(filter));
    }

    public static Predicate buildPredicate(OrderFilter filter) {
        QPredicate and = QPredicate.builder();
        QPredicate or  = QPredicate.builder();
        if (filter.clientId() != null){
            and.add(filter.clientId(), ORDER.user.id::eq);
        } else {
            and
                .add(filter.email(),                ORDER.user.email::containsIgnoreCase)
                .add(filter.role(),                 ORDER.user.role::eq);
        }
        and
                .add(filter.id(),                   ORDER.id::eq)
                .add(filter.afterCreatedAt(),       ORDER.createdAt::after)
                .add(filter.beforeCreatedAt(),      ORDER.createdAt::before)
                .add(filter.name(),                 ORDER.orderProducts.any().product.name::containsIgnoreCase)
                .add(filter.description(),          ORDER.orderProducts.any().product.description::containsIgnoreCase);
        if (filter.statuses() != null){
            for (Status status :
                    filter.statuses()) {
                or.add(status, ORDER.status::eq);
            }
        }
        if (filter.minTotalPrice() != null || filter.maxTotalPrice() != null) {
            JPQLQuery<BigDecimal> subquery = JPAExpressions
                    .select(QProduct.product.price.multiply(ORDER_PRODUCT.quantity.castToNum(BigDecimal.class)).sum())
                            .from(ORDER_PRODUCT)
                            .innerJoin(ORDER_PRODUCT.product, PRODUCT)
                            .where(ORDER_PRODUCT.order.id.eq(ORDER.id));
            and
                    .add(filter.minTotalPrice(), subquery::goe)
                    .add(filter.maxTotalPrice(), subquery::loe);
        }
        Predicate buildOr  = or.buildOr();
        Predicate buildAnd = and.buildAnd();
        Predicate[] predicates = {buildOr, buildAnd};
        return ExpressionUtils.allOf(predicates);
    }
}
