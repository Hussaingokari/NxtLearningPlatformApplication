package com.coders.nextlearningplatform.Service;

import org.springframework.stereotype.Service;

import com.coders.nextlearningplatform.Entity.Course;
import com.coders.nextlearningplatform.Entity.StudentCourse;
import com.coders.nextlearningplatform.Entity.User;
import com.coders.nextlearningplatform.Repository.CourseRepository;
import com.coders.nextlearningplatform.Repository.StudentCourseRepository;
import com.coders.nextlearningplatform.Repository.UserRepository;
import com.coders.nextlearningplatform.exception.StudentnotFoundException;

import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.List;
@Service
public class CourseService {
	

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentCourseRepository studentCourseRepository;

    @Autowired
    private UserRepository userRepository;

    // Admin create course
    public Course createCourse(Course course) {
    	
    	System.err.print("  at courseeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
        return courseRepository.save(course);
    }

    // Admin update course
    public Course updateCourse(Long courseId, Course updatedCourse) {
        Course course = courseRepository.findById(courseId).orElseThrow();
        course.setCourseName(updatedCourse.getCourseName());
        course.setDescription(updatedCourse.getDescription());
        course.setFee(updatedCourse.getFee());
        return courseRepository.save(course);
    }

    // Admin delete course
    public void deleteCourse(Long courseId) {
        courseRepository.deleteById(courseId);
    }

    // Student enroll course
    public StudentCourse enrollCourse(Long studentId, Long courseId) {

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new StudentnotFoundException("Student not Found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        StudentCourse sc = new StudentCourse();
        sc.setStudent(student);
        sc.setCourse(course);
        sc.setEnrolledDate(LocalDate.now());

        return studentCourseRepository.save(sc);
    }

    // Student view enrolled courses
    public List<StudentCourse> getStudentCourses(Long studentId) {
        return studentCourseRepository.findByStudentId(studentId);
    }

    // View all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

	
}
