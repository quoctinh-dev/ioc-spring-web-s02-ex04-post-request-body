package com.rikkei.taskmanagement.controllers;

import com.rikkei.taskmanagement.models.User;
import com.rikkei.taskmanagement.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    public ResponseEntity< List<User>> getAllUsers(
        @RequestParam (required = false, defaultValue = "" ) String search
    )
    {
        return ResponseEntity.ok(userService.findAllUsers().stream()
                .filter(user ->user.getUsername() != null && user.getUsername().toLowerCase().contains(search) ).toList()
        );
    }




}
