package com.cje0052.booksystem.controllers;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserBookCheckoutEntity;
import com.cje0052.booksystem.entity.UserEntity;
import com.cje0052.booksystem.model.CheckoutRequest;
import com.cje0052.booksystem.model.ReturnRequest;
import com.cje0052.booksystem.services.BookServiceImpl;
import com.cje0052.booksystem.services.BookSystemUserServiceImpl;
import com.cje0052.booksystem.services.CheckoutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/checkout")
@CrossOrigin(origins = "http://localhost:5176/")
public class CheckoutController {

    @Autowired
    private BookServiceImpl bookService;

    @Autowired
    private BookSystemUserServiceImpl userService;

    @Autowired
    private CheckoutService checkoutService;

    @Operation(
            summary = "Checks out a book",
            description = "Allows a user to check out a specified book"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book checked out"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PostMapping("/checkoutBook")
    public ResponseEntity<UserBookCheckoutEntity> checkoutBook(CheckoutRequest request) {

        UserBookCheckoutEntity checkoutEntity = new UserBookCheckoutEntity();
        BookEntity bookEntity = bookService.findBookById(request.getBookId());
        checkoutEntity.setBookId(bookEntity);

        UserEntity userEntity = userService.findUserById(request.getUserId());
        checkoutEntity.setUserId(userEntity);

        checkoutEntity = checkoutService.checkoutBook(checkoutEntity);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(checkoutEntity);
    }

    @Operation(
            summary = "Returns a book",
            description = "Allows a user to return book they currently have checked out"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book returned"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping("/returnBook")
    public ResponseEntity<UserBookCheckoutEntity> returnBook(ReturnRequest request) {

        UserBookCheckoutEntity checkoutEntity = new UserBookCheckoutEntity();
        BookEntity bookEntity = bookService.findBookById(request.getBookId());
        checkoutEntity.setBookId(bookEntity);

        checkoutEntity.setId(request.getId());

        UserEntity userEntity = userService.findUserById(request.getUserId());
        checkoutEntity.setUserId(userEntity);

        checkoutEntity = checkoutService.returnBook(checkoutEntity);
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(checkoutEntity);
    }
}

