package com.coders.nextlearningplatform.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coders.nextlearningplatform.Entity.Book;

public interface BookRepository  extends JpaRepository<Book, Long>{
	

}
