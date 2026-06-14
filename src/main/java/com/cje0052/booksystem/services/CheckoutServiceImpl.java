package com.cje0052.booksystem.services;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserBookCheckoutEntity;
import com.cje0052.booksystem.repository.BookRepository;
import com.cje0052.booksystem.repository.CheckoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CheckoutServiceImpl implements CheckoutService{

    @Autowired
    private BookServiceImpl bookService;

    @Autowired
    private CheckoutRepository checkoutRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public UserBookCheckoutEntity checkoutBook(UserBookCheckoutEntity checkoutEntity) {
        // Check if book is available
        if (bookService.isBookAvailableForCheckout(checkoutEntity.getBookId().getId())) {
            // Create new checkout record
            checkoutEntity.setCheckoutTime(LocalDateTime.now());
            checkoutRepository.save(checkoutEntity);
            // Mark book record as unavailable
            BookEntity updateBook = checkoutEntity.getBookId();
            updateBook.setCheckedOutBy(checkoutEntity.getUserId());
            bookRepository.save(updateBook);
            return checkoutEntity;

        }
        else {
            throw new RuntimeException("Book is not available currently");
        }
    }

    @Override
    public UserBookCheckoutEntity returnBook(UserBookCheckoutEntity checkoutEntity) {
        //TODO Fix this Bug: Consider adding addition check if checkedOutByIsNull cause it may NPE
        //Check if user on the return is the same user that currently has the book checked out.
        if (checkoutEntity.getUserId().getId().equals(
                bookService.findBookById(checkoutEntity.getBookId().getId()).getCheckedOutBy().getId())) {
            UserBookCheckoutEntity originalCheckoutEntity = checkoutRepository.findById(checkoutEntity.getId())
                    .orElseThrow(() -> new RuntimeException("Checkout record not found"));

            originalCheckoutEntity.setReturnTime(LocalDateTime.now());

            checkoutRepository.save(originalCheckoutEntity);

            BookEntity updateBook = originalCheckoutEntity.getBookId();
            updateBook.setCheckedOutBy(null);
            bookRepository.save(updateBook);
            return checkoutEntity;
        }
        else {
            throw new RuntimeException("Cannot return book that user doesn't have checked out");
        }

    }
}
