package com.library.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.library.dao.BookDao;
import com.library.entity.Books;
import com.library.entity.ResponseStructure;
import com.library.exception.BookNotFoundException;

@Service
public class BookService {
	
	@Autowired
	private BookDao bookDao;
	//ADD BOOK
	public ResponseEntity<ResponseStructure<Books>> addBooks(Books books){
		ResponseStructure<Books> structure = new ResponseStructure<Books>();
		structure.setData(bookDao.addBooks(books));
		structure.setMessage("Books added Successfully");
		structure.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<ResponseStructure<Books>> (structure, HttpStatus.CREATED);
	}
	//GET ALL BOOKS
	public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(Books books){
		ResponseStructure<List<Books>> structure = new ResponseStructure<List<Books>>();
		
		List<Books> recBooks = bookDao.getAllBooks();
		if (!recBooks.isEmpty()) {
			structure.setMessage("Books found");
			structure.setData(recBooks);
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<List<Books>>> (structure, HttpStatus.OK);
		}
		throw new BookNotFoundException("Books Not Found Exception");
	}
	//GET BOOK BY ID
	public ResponseEntity<ResponseStructure<Optional<Books>>> getBookById(int id){
		ResponseStructure<Optional<Books>> structure = new ResponseStructure<Optional<Books>>();
		Optional<Books> recBook = bookDao.getBookById(id);
		if(!recBook.isEmpty())
		{
			structure.setMessage("Book find By ID" +id);
			structure.setData(recBook);
			structure.setStatusCode(HttpStatus.ACCEPTED.value());
			
			return new ResponseEntity<ResponseStructure<Optional<Books>>>(structure, HttpStatus.ACCEPTED);
		}
		throw new BookNotFoundException("Book Not Found");
	}
	//UPDATE BOOKS BY ID
	public ResponseEntity<ResponseStructure<Books>> udateBooksById(Books books, int id)
	{
		ResponseStructure<Books> structure = new ResponseStructure<Books>();
		
		Optional<Books> recBooks = bookDao.getBookById(id);
		if(recBooks.isPresent()) {
			Books existBooks = recBooks.get();
			existBooks.setTitle(books.getTitle());
			existBooks.setAuthor(books.getAuthor());
			existBooks.setPublisher(books.getPublisher());
			existBooks.setIsbn(books.getIsbn());
			existBooks.setCategory(books.getCategory());
			existBooks.setAvailableCopies(books.getAvailableCopies());
			existBooks.setPublisher(books.getPublisher());
			existBooks.setTotalCopies(books.getTotalCopies());
			
			Books updateBooks = bookDao.addBooks(existBooks);
			
			structure.setMessage("Updated Successfuly" +id);
			structure.setData(updateBooks);
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Books>>(structure, HttpStatus.OK);
		}
		throw new BookNotFoundException("Not updated");
	}
	
	//DELETE BOOK BY ID
	public ResponseEntity<ResponseStructure<String>> deleteById(int id){
		ResponseStructure<String> structure = new ResponseStructure<String>();
		Optional<Books> recBook = bookDao.getBookById(id);
		if(recBook.isPresent()) {
			bookDao.deleteById(id);
			structure.setMessage("Book Delete By ID");
			structure.setData("Delete Successfully");
			structure.setStatusCode(HttpStatus.NO_CONTENT.value());
			
			return new ResponseEntity<ResponseStructure<String>> (structure, HttpStatus.NO_CONTENT);
		}
		throw new BookNotFoundException("Book Not found Exception with your ID : " +id);
	}
}
