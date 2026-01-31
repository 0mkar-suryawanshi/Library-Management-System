package com.library.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.library.entity.Books;
import com.library.entity.ResponseStructure;
import com.library.service.BookService;

@RestController
public class BooksController {

	@Autowired
	private BookService bookService;

	@PostMapping(value = ("/addBooks"))
	public ResponseEntity<ResponseStructure<Books>> addBooks(@RequestBody Books books) {
		return bookService.addBooks(books);
	}

	@GetMapping(value = "/getAllBooks")
	public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(@RequestBody Books books) {
		return bookService.getAllBooks(books);
	}

	@GetMapping(value = "/book/{id}")
	public ResponseEntity<ResponseStructure<Optional<Books>>> getBookById(@PathVariable int id) {
		return bookService.getBookById(id);
	}

	@PutMapping(value = "/updateBooks/{id}")
	public ResponseEntity<ResponseStructure<Books>> udateBooksById(@RequestBody Books books,@PathVariable int id) {
		return bookService.udateBooksById(books, id);
	}
	@DeleteMapping(value = "/deleteBook/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteById(@PathVariable int id){
		return bookService.deleteById(id);
	}


}
