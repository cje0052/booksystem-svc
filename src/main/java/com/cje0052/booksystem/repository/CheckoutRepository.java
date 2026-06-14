package com.cje0052.booksystem.repository;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserBookCheckoutEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CheckoutRepository extends JpaRepository<UserBookCheckoutEntity, Long> {
}
