package com.cje0052.booksystem.services;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserBookCheckoutEntity;

public interface CheckoutService {
    UserBookCheckoutEntity checkoutBook(UserBookCheckoutEntity checkoutEntity);
    UserBookCheckoutEntity returnBook(UserBookCheckoutEntity checkoutEntity);

}
