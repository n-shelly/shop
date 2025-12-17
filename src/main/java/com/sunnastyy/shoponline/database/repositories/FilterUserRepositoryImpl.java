package com.sunnastyy.shoponline.database.repositories;

import com.sunnastyy.shoponline.database.entity.QUser;
import com.sunnastyy.shoponline.database.entity.User;
import com.sunnastyy.shoponline.dto.UserFilter;
import com.sunnastyy.shoponline.http.predicates.QPredicate;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;

import jakarta.persistence.EntityManager;
import java.util.Optional;

@RequiredArgsConstructor
public class FilterUserRepositoryImpl implements FilterUserRepository {

    private final EntityManager entityManager;

    @Override
    public Optional<User> findByFilter(UserFilter filter) {
        return Optional.ofNullable(filterQuery(filter).fetchFirst());
    }

    private JPAQuery<User> filterQuery(UserFilter filter) {
        return new JPAQuery<User>(entityManager)
                .select(QUser.user)
                .from(QUser.user)
                .where(buildPredicate(filter));
    }

    public static Predicate buildPredicate(UserFilter filter) {
        return QPredicate.builder()
                .add(filter.id(), QUser.user.id::eq)
                .add(filter.email(), QUser.user.email::containsIgnoreCase)
                .add(filter.role(), QUser.user.role::eq)
                .buildAnd();
    }
}
