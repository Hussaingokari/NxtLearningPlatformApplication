package com.coders.nextlearningplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.coders.nextlearningplatform.security.CustomerDetailsService;
import com.coders.nextlearningplatform.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {
	 private final JwtAuthenticationFilter jwtAuthenticationFilter;
	    private final CustomerDetailsService userDetailsService;

	    public SecurityConfig(
	            JwtAuthenticationFilter jwtAuthenticationFilter,
	            CustomerDetailsService userDetailsService) {
	        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	        this.userDetailsService = userDetailsService;
	    }

	    //password encoder
	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    // authentication manager
	    @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }

	    //  Security rules why this security concerns means because the role based authenctation will be seen and also we need to use the role based login so we need to use the security code of this
	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	        http
	        .csrf(csrf -> csrf.disable())
	        .sessionManagement(session ->
	            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	        )

	        .authorizeHttpRequests(auth -> auth

	            //public it will be accept any person even admin or std
	            .requestMatchers(
	                "/api/auth/**",
	                "/api/v1/users/add"
	            ).permitAll()

	            // std
	            .requestMatchers(
	                // course std
	                "/api/v1/courses/enroll",
	                "/api/v1/courses/student/**",

	                // attendace std
	                "/api/attendance/checkin/**",
	                "/api/attendance/checkout/**",
	                "/api/attendance/student/**",

	                //library request
	                "/api/library/request",
	                "/api/library/student/**"
	            ).hasRole("STUDENT")

	            // admin
	            .requestMatchers(
	                // course admin
	                "/api/v1/courses",         
	                "/api/v1/courses/*",        
	                "/api/v1/courses/get",      

	                // users
	                "/api/v1/users/**",

	                // attendance
	                "/api/attendance/all",

	                //library-admin will need to appprove
	                "/api/library/approve/**",
	                "/api/library/reject/**",
	                "/api/library/requests",
	                "/api/library/books"
	            ).hasRole("ADMIN")

	            .anyRequest().authenticated()
	        )

	        .userDetailsService(userDetailsService)
	        .addFilterBefore(jwtAuthenticationFilter,
	                UsernamePasswordAuthenticationFilter.class);

	    return http.build();
	    	
	    	
	    
	    	
	    }

	
}
