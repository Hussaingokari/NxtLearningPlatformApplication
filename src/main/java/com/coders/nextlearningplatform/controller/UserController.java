package com.coders.nextlearningplatform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coders.nextlearningplatform.Entity.User;
import com.coders.nextlearningplatform.Repository.UserRepository;
import com.coders.nextlearningplatform.Service.EmailService;
import com.coders.nextlearningplatform.Service.UserService;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private UserRepository userRepository;
    // ADMIN: create user
//    @PostMapping("/add")
//    public User addUser(@RequestBody User user) {
//    	System.err.println("errrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrr");
//        return userService.createUser(user);
//    }

    // admin view all the users
    
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // admin will be get user id
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    
    @PostMapping("/add")
    public User addUser(@RequestBody User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);

        //send email
        emailService.sendEmail(
            user.getEmail(),
            "Registration Successful",
            "Welcome " + user.getName() + " to Next Learning Platform!"
        );

        return savedUser;
    }
}
