package com.cje0052.booksystem.model;

import lombok.Data;

@Data
public class CheckoutRequest {
    Long userId;
    Long bookId;
}
