package com.coders.nextlearningplatform.Entity;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
    name = "student_courses",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "course_id"})
    }
)
public class StudentCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Student who enrolled
    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private User student;

    // Course enrolled into
    @ManyToOne(optional = false)
    @JoinColumn(name = "course_id")
    private Course course;

    private LocalDate enrolledDate;

    public StudentCourse() {}

    public StudentCourse(User student, Course course, LocalDate enrolledDate) {
        this.student = student;
        this.course = course;
        this.enrolledDate = enrolledDate;
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    public User getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDate getEnrolledDate() {
        return enrolledDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudent(User student) {
        this.student = student;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void setEnrolledDate(LocalDate enrolledDate) {
        this.enrolledDate = enrolledDate;
    }
}
