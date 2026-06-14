package com.cje0052.booksystem.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "BOOKSYSTEM_USER")
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String emailAddress;

}

