package com.cje0052.booksystem.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "USER_BOOK_CHECKOUT")
@Data
public class UserBookCheckoutEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity userId;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private BookEntity bookId;

    private LocalDateTime checkoutTime;

    private LocalDateTime returnTime;

}
