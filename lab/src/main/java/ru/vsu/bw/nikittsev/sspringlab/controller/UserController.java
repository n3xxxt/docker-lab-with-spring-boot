package ru.vsu.bw.nikittsev.sspringlab.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.vsu.bw.nikittsev.sspringlab.dto.user.CreateUserRequest;
import ru.vsu.bw.nikittsev.sspringlab.dto.user.CreateUserResponse;
import ru.vsu.bw.nikittsev.sspringlab.models.User;
import ru.vsu.bw.nikittsev.sspringlab.services.UserService;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    final private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody @Valid CreateUserRequest createUserRequest) {
        CreateUserResponse response = userService.createUser(createUserRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
