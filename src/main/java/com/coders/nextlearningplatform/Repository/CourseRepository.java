   package com.coders.nextlearningplatform.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coders.nextlearningplatform.Entity.Course;
import com.coders.nextlearningplatform.Entity.StudentCourse;

public interface CourseRepository extends JpaRepository<Course, Long> {
	

	
	
}
