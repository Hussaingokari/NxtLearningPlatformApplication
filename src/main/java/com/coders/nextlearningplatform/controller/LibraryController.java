package com.coders.nextlearningplatform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coders.nextlearningplatform.Entity.Book;
import com.coders.nextlearningplatform.Entity.LibraryRequest;
import com.coders.nextlearningplatform.Service.LibraryService;
import com.coders.nextlearningplatform.dto.BookReqDto;
import com.coders.nextlearningplatform.responsedto.ApiResponse;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    @Autowired   
    private LibraryService libraryService;


    //here admin will be add the books 
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("/books")
    public ResponseEntity<ApiResponse<Book>> addBook(@RequestBody Book book) {

        Book saved = libraryService.addBook(book);

        return ResponseEntity.ok(new ApiResponse<>("Book added successfully", saved)
        );
    }
    
    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping("/books")
    public ResponseEntity<ApiResponse<List<Book>>> getbooks(){
    	return ResponseEntity.ok(new ApiResponse<>("Get All Books ",libraryService.getAllBooks()));
    	}



  // std will send the request to admin and see the std details
    @PreAuthorize("hasAnyRole('STUDENT')")
    @PostMapping("/request")
    public ResponseEntity<ApiResponse<LibraryRequest>> requestBook(@RequestBody BookReqDto dto) {

        LibraryRequest req = libraryService.requestBook(dto.getStudentid(),dto.getBookid());

        return ResponseEntity.ok(
            new ApiResponse<>("Book request submitted", req)
        );
    }
    
 //here admin will approve the request will approve based on request id
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/approve/{requestId}")
    public ResponseEntity<ApiResponse<LibraryRequest>> approve( @PathVariable Long requestId) {
    	
        return ResponseEntity.ok( new ApiResponse<>("Request approved",libraryService.approveRequest(requestId)));
    }


    // admin will be reject
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/reject/{requestId}")
    public LibraryRequest reject(@PathVariable Long requestId) {
        return libraryService.rejectRequest(requestId);
    }

    //std view own request
    @PreAuthorize("hasAnyRole('STUDENT')")
    @GetMapping("/student/{studentId}")
    public List<LibraryRequest> studentRequests(@PathVariable Long studentId) {
        return libraryService.getStudentRequests(studentId);
    }

    // admin view all the requests
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/requests")
    public List<LibraryRequest> allRequests() {
        return libraryService.getAllRequests();
    }
   
}
