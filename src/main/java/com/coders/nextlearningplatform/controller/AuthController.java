package com.coders.nextlearningplatform.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coders.nextlearningplatform.Entity.User;
import com.coders.nextlearningplatform.Repository.UserRepository;
import com.coders.nextlearningplatform.Service.JwtService;
import com.coders.nextlearningplatform.dto.JwtResponse;
import com.coders.nextlearningplatform.dto.LoginRequest;
import com.coders.nextlearningplatform.dto.LoginResponse;
import com.coders.nextlearningplatform.responsedto.ApiResponse;
import com.coders.nextlearningplatform.security.CustomerDetailsService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	 @Autowired
	    private AuthenticationManager authenticationManager;
	 
	 @Autowired
	 private UserRepository userRepository;

	    @Autowired
	    private JwtService jwtService;

	    // find the  user
	    @PostMapping("/login")
	    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
	        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("Email not found"));

	        //  for login purpose i need to give the login and password
	        Authentication authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken( request.getEmail(),request.getPassword())
	        );

	        // generate JWT token
	        String token = jwtService.generateToken(
	                user.getEmail(),
	                user.getId(),
	                user.getRole().name()
	        );

	        // prepare response DTO
	        LoginResponse loginResponse = new LoginResponse(
	                token,
	                user.getId(),
	                user.getEmail(),
	                user.getRole().name()
	        );

	        // wrap with ApiResponse
	        return ResponseEntity.ok(
	                new ApiResponse<>("Login successful", loginResponse)
	        );
	    }



}
