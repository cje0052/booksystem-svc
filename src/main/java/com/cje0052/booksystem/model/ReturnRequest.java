package com.cje0052.booksystem.model;

import lombok.Data;

@Data
public class ReturnRequest {
    Long id;
    Long userId;
    Long bookId;
}
