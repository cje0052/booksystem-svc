package com.cje0052.booksystem.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "BOOK")
@Data
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    @ManyToOne
    @JoinColumn(name = "checked_out_by")
    private UserEntity checkedOutBy;

}

