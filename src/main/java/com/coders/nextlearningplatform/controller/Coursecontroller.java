package com.coders.nextlearningplatform.controller;





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.coders.nextlearningplatform.Entity.Course;
import com.coders.nextlearningplatform.Entity.StudentCourse;
import com.coders.nextlearningplatform.Service.CourseService;
import com.coders.nextlearningplatform.dto.StudentEnrollRequest;
import com.coders.nextlearningplatform.responsedto.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class Coursecontroller {
	  @Autowired
	    private CourseService courseService;

	    // admin create course
	  //  @PostMapping
//	    public Course create(@RequestBody Course course) {
//	    	System.err.print("helooeeeeeeeeeeeeeeeeeeeeee");
//	        return courseService.createCourse(course);
//	    }
	  
	  
	  // this i change
	    @PostMapping
	    public ResponseEntity<ApiResponse<Course>> create(@RequestBody Course course) {
	        Course saved = courseService.createCourse(course);
	        return ResponseEntity.ok(new ApiResponse<>("Course created successfully", saved));
	    }


	    // View all courses(clear)
	    @GetMapping("/all")
	    public List<Course> allCourses() {
	    	return courseService.getAllCourses();
	    }
	    
	    // admin will update course
	    @PutMapping("/{courseId}")
	    public Course update(@PathVariable Long courseId, @RequestBody Course course) {
	        return courseService.updateCourse(courseId, course);
	    }

	    // admin  will be delete course// be rember if i need to delete the course then here first we need to delete the child id first then you can delete the course  it will possible  so we cannot delete the course first it will not possible it
	    @DeleteMapping("/{courseId}")
	    public void delete(@PathVariable Long courseId) {
	        courseService.deleteCourse(courseId);
	    }

	    // student enroll(clear)
	    @PreAuthorize("hasRole('STUDENT')")//is part of Spring Security method-level authorization. It restricts access to a method based on the user’s role before the method executes
	    @PostMapping("/enroll")
	    public StudentCourse enroll(@RequestBody StudentEnrollRequest enroll) {
	        return courseService.enrollCourse(enroll.getStudentId(), enroll.getCourseId());
	    }

	    // student view enrolled courses(clear) need std token which std you need to want
	    @GetMapping("/student/{studentId}")
	    public List<StudentCourse> studentCourses(@PathVariable Long studentId) {
	        return courseService.getStudentCourses(studentId);
	    }
	    
	   

}
