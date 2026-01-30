package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entity.Books;

public interface BooksRepository extends JpaRepository<Books, Integer> {
	
	

	
}
