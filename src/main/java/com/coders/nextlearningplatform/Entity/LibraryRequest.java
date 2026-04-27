package com.coders.nextlearningplatform.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "library_requests")
public class LibraryRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Student who requested
    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private User student;

    // Book requested
    @ManyToOne(optional = false)
    @JoinColumn(name = "book_id")
    private Book book;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;

    private LocalDateTime requestDate;
    private LocalDateTime approvalDate;

    public LibraryRequest() {}

    public LibraryRequest(User student, Book book) {
        this.student = student;
        this.book = book;
        this.status = RequestStatus.PENDING;
        this.requestDate = LocalDateTime.now();
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    public User getStudent() {
        return student;
    }

    public Book getBook() {
        return book;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public LocalDateTime getApprovalDate() {
        return approvalDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudent(User student) {
        this.student = student;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void setApprovalDate(LocalDateTime approvalDate) {
        this.approvalDate = approvalDate;
    }
}
