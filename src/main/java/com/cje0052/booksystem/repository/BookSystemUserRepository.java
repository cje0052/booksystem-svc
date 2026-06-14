package com.cje0052.booksystem.repository;

import com.cje0052.booksystem.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookSystemUserRepository extends JpaRepository<UserEntity, Long> {
}
