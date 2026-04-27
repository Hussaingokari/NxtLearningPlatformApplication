package com.coders.nextlearningplatform.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.nextlearningplatform.Entity.Book;
import com.coders.nextlearningplatform.Entity.LibraryRequest;
import com.coders.nextlearningplatform.Entity.RequestStatus;
import com.coders.nextlearningplatform.Entity.User;
import com.coders.nextlearningplatform.Repository.BookRepository;
import com.coders.nextlearningplatform.Repository.LibraryRequestRepository;
import com.coders.nextlearningplatform.Repository.UserRepository;
import com.coders.nextlearningplatform.exception.StudentnotFoundException;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LibraryRequestRepository requestRepository;
    
    @Autowired
    private EmailService emailService;

    // admin will be add the books
    public Book addBook(Book book) {
        book.setAvailableCopies(book.getTotalCopies());
        return bookRepository.save(book);
    }

    // std will be request the books
    public LibraryRequest requestBook(Long studentId, Long bookId) {

    	User student = userRepository.findById(studentId).orElseThrow(() -> new StudentnotFoundException("Student not found"));

        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
        	throw new RuntimeException("No copies available");
        }

        LibraryRequest request = new LibraryRequest(student, book);
        request.setStatus(RequestStatus.PENDING);

        LibraryRequest saved = requestRepository.save(request);

        // email to admin
        emailService.sendEmail(
                "admin@gmail.com",
                "New Book Request",
                "Student " + student.getName() +
                " requested book: " + book.getTitle()
        );

        return saved;
    }

    // admin will be approve the request
    public LibraryRequest approveRequest(Long requestId) {

    	 LibraryRequest request = requestRepository.findById(requestId) .orElseThrow(() -> new RuntimeException("Request not found"));

    	    Book book = request.getBook();

    	    if (book.getAvailableCopies() <= 0) {
    	        throw new RuntimeException("No copies available");
    	    }

    	    request.setStatus(RequestStatus.APPROVED);
    	    request.setApprovalDate(LocalDateTime.now());

    	    book.setAvailableCopies(book.getAvailableCopies() - 1);
    	    bookRepository.save(book);

    	    LibraryRequest saved = requestRepository.save(request);

    	    // email to std
    	    emailService.sendEmail(
    	            request.getStudent().getEmail(),
    	            "Book Approved",
    	            "Hello " + request.getStudent().getName() +
    	            ", your request for book '" + book.getTitle() +
    	            "' is APPROVED."
    	    );

    	    return saved;
    }

    // admin will be reject the request
    public LibraryRequest rejectRequest(Long requestId) {

    	 LibraryRequest request = requestRepository.findById(requestId) .orElseThrow(() -> new RuntimeException("Request not found"));

    	    request.setStatus(RequestStatus.REJECTED);
    	    request.setApprovalDate(LocalDateTime.now());

    	    LibraryRequest saved = requestRepository.save(request);

    	    // getting the email to std
    	    emailService.sendEmail(
    	            request.getStudent().getEmail(),
    	            "Book Rejected",
    	            "Hello " + request.getStudent().getName() +
    	            ", your request for book '" +
    	            request.getBook().getTitle() +
    	            "' is REJECTED."
    	    );

    	    return saved;
    }

    // std view own request
    public List<LibraryRequest> getStudentRequests(Long studentId) {
        return requestRepository.findByStudentId(studentId);
    }

    // admin view all requests
    public List<LibraryRequest> getAllRequests() {
        return requestRepository.findAll();
    }
    
    public List<Book> getAllBooks(){
    	return bookRepository.findAll();
    }
}
