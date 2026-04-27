package com.coders.nextlearningplatform.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coders.nextlearningplatform.Entity.User;

public interface UserRepository  extends JpaRepository<User, Long>{

	    Optional<User> findByEmail(String email);

		boolean existsByEmail(String email);
}
