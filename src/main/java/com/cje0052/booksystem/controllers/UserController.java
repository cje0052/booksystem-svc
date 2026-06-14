package com.cje0052.booksystem.controllers;

import com.cje0052.booksystem.entity.UserEntity;
import com.cje0052.booksystem.model.UserRequest;
import com.cje0052.booksystem.services.BookSystemUserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/user")
@CrossOrigin(origins = "http://localhost:5176/")
public class UserController {

    @Autowired
    private BookSystemUserServiceImpl bookSystemUserService;

    @Operation(
            summary = "Creates a new Book System User",
            description = "Creates a new Book System User in the database"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "New Users Created"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping
    public ResponseEntity<UserEntity> addUser(@RequestBody UserRequest userRequest) {
        UserEntity userEntity = new UserEntity();
        userEntity.setFirstName(userRequest.getFirstName());
        userEntity.setLastName(userRequest.getLastName());
        userEntity.setEmailAddress(userRequest.getEmail());
        userEntity = bookSystemUserService.addUser(userEntity);
        return ResponseEntity.
                status(HttpStatus.CREATED)
                .body(userEntity);
    }

    @Operation(
            summary = "Gets Users",
            description = "Gets all users in the book system"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User list retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @GetMapping("/allUsers")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        List <UserEntity> users;
        users = bookSystemUserService.getAllUsers();
        return ResponseEntity.
                status(HttpStatus.CREATED)
                .body(users);
    }
}
