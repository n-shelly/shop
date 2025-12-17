package com.sunnastyy.shoponline.database.repositories;

import com.sunnastyy.shoponline.database.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer>, QuerydslPredicateExecutor<User>, FilterUserRepository {

    @Override
    @NonNull
    @EntityGraph(attributePaths = {"userDetails", "userAddress"})
    List<User> findAll();

    Optional<User> findTopBy();

    Optional<User> findByEmail(String email);
}
