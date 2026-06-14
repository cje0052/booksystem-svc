package com.cje0052.booksystem.controllers;

import com.cje0052.booksystem.entity.BookEntity;
import com.cje0052.booksystem.entity.UserEntity;
import com.cje0052.booksystem.model.BookRequest;
import com.cje0052.booksystem.services.BookServiceImpl;
import com.cje0052.booksystem.services.BookSystemUserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@CrossOrigin(origins = "http://localhost:5176/")
public class BookController {

    @Autowired
    private BookServiceImpl bookService;

    @Autowired
    private BookSystemUserServiceImpl userService;

    @Operation(
            summary = "Gets a list of books in library database",
            description = "Gets a list of book record from the database"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book list returned"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @GetMapping
    public ResponseEntity<List <BookEntity>> getBooks() {
        List <BookEntity> books = bookService.getBooks();
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(books);
    }

    @Operation(
            summary = "Gets a list of checked out books",
            description = "Gets a list of checked out books by user"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Checked out book list returned"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @GetMapping("/checked-out/{userId}")
    public ResponseEntity<List <BookEntity>> getCheckedOutBooksByUser(@PathVariable Long userId) {
        UserEntity userEntity = userService.findUserById(userId);

        List <BookEntity> books = bookService.getCheckedOutBooksByUser(userEntity);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(books);
    }

    @Operation(
            summary = "Adds a new Book",
            description = "Adds a new Book to the library Database"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Added book returned"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping
    public ResponseEntity <BookEntity> addBook(@RequestBody BookRequest request) {
        BookEntity bookEntity =
                new BookEntity();
        bookEntity.setTitle(request.getTitle());
        bookEntity.setAuthor(request.getAuthor());
        bookEntity = bookService.addBook(bookEntity);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookEntity);
    }

    @Operation(
            summary = "Gets all available books",
            description = "Books all available books in the library system"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Available books returned"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @GetMapping("/available")
    public ResponseEntity <List <BookEntity>> getAvailableBooks() {
        List <BookEntity> bookEntities = bookService.getAllAvailableBooks();
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookEntities);
    }
}