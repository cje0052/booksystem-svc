package com.cje0052.booksystem.services;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserEntity;
import com.cje0052.booksystem.exception.BookNotFoundException;
import com.cje0052.booksystem.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServiceImpl implements BookService{

    @Autowired
    private BookRepository bookRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(BookServiceImpl.class);

    public List<BookEntity> getBooks() {
        return bookRepository.findAll();
    }

    @Transactional
    public BookEntity addBook(BookEntity bookEntity) {
        bookRepository.save(bookEntity);
        logger.info("Book Added!");
        return bookEntity;
    }

    public List<BookEntity> getCheckedOutBooksByUser(UserEntity userEntity) {
        return bookRepository.findByCheckedOutById(userEntity.getId());
    }

    public BookEntity findBookById(Long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
    }

    public boolean isBookAvailableForCheckout(Long bookId) {
        return findBookById(bookId).getCheckedOutBy() == null;
    }

    public List<BookEntity> getAllAvailableBooks() {
        return bookRepository.findByCheckedOutByIsNull();
    }
}
