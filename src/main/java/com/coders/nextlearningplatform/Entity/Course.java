package com.coders.nextlearningplatform.Entity;


import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String courseName;

    private String description;

    @Column(nullable = false)
    private Double fee;

    public Course() {}

    public Course(String courseName, String description, Double fee) {
        this.courseName = courseName;
        this.description = description;
        this.fee = fee;
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public Double getFee() {
        return fee;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }
}
