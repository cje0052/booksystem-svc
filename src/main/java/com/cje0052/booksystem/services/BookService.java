package com.cje0052.booksystem.services;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserEntity;

import java.util.List;

public interface BookService {

    List<BookEntity> getBooks();

    BookEntity addBook(BookEntity bookEntity);

    List <BookEntity> getCheckedOutBooksByUser(UserEntity userEntity);

    List<BookEntity> getAllAvailableBooks();

    }
