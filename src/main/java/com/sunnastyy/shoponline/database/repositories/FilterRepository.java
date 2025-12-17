package com.sunnastyy.shoponline.database.repositories;

import java.util.Optional;

public interface FilterRepository<F, E> {

    Optional<E> findByFilter(F filter);
}
