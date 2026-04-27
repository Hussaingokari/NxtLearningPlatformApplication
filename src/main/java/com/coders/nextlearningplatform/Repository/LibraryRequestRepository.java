package com.coders.nextlearningplatform.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coders.nextlearningplatform.Entity.LibraryRequest;

public interface LibraryRequestRepository extends JpaRepository<LibraryRequest, Long> {
	
	  List<LibraryRequest> findByStudentId(Long studentId);

}
