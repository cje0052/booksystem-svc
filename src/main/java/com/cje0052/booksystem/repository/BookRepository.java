package com.cje0052.booksystem.repository;

import com.cje0052.booksystem.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {

    List<BookEntity> findByCheckedOutById(Long userId);
    List<BookEntity> findByCheckedOutByIsNull();

}
