
package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.User;
import com.exam.onlineexam.service.UserService;
import com.exam.onlineexam.dto.UserResponse;
import com.exam.onlineexam.dto.ChangePasswordRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Register Student
    @PostMapping("/register")
    public ResponseEntity<User> registerStudent(@RequestBody User user) {

        User savedUser = userService.registerStudent(user);

        savedUser.setPassword(null);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllStudents() {

        List<UserResponse> students = userService.getAllStudents();

        return ResponseEntity.ok(students);
    }

    // Change Password
    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @RequestBody ChangePasswordRequest request) {

        userService.changePassword(request);

        return ResponseEntity.ok("Password changed successfully");
    }
}
