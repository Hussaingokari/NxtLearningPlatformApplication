package com.coders.nextlearningplatform.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coders.nextlearningplatform.Entity.StudentCourse;

public interface StudentCourseRepository extends JpaRepository<StudentCourse, Long>{
	
              List<StudentCourse>findByStudentId(Long StudentId);
              
}
