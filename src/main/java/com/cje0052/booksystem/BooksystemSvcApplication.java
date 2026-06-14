package com.cje0052.booksystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.cje0052.booksystem")
public class BooksystemSvcApplication{

	public static void main(String[] args) {
		SpringApplication.run(BooksystemSvcApplication.class, args);
	}

}
