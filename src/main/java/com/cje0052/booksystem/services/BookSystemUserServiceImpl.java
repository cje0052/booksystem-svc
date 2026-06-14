package com.cje0052.booksystem.services;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserEntity;
import com.cje0052.booksystem.repository.BookSystemUserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookSystemUserServiceImpl implements  BookSystemUserService{

    @Autowired
    private BookSystemUserRepository bookSystemUserRepository;

    @Transactional
    public UserEntity addUser(UserEntity userEntity) {
        bookSystemUserRepository.save(userEntity);
        return userEntity;
    }

    public UserEntity findUserById(Long userId) {
        return bookSystemUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
    }

    public List<UserEntity> getAllUsers(){
        return bookSystemUserRepository.findAll();

    }
}
