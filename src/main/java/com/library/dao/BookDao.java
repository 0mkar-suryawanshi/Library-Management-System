package com.library.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.Books;
import com.library.repository.BooksRepository;

@Repository
public class BookDao {

	@Autowired
	private BooksRepository booksRepository;
	
	//ADD BOOK
	public Books addBooks(Books books) {
		return booksRepository.save(books);
	}
	//GET ALL BOOK
	public List<Books> getAllBooks(){
		return booksRepository.findAll();
	}
	//GET BOOK BY ID
	public Optional<Books> getBookById(int id){
		return booksRepository.findById(id);
	}
	
	//UPDATE BOOK BY ID
	public Books uodateBookById(Books book) {
		return booksRepository.save(book);
	}
	//DELETE BOOK BY ID
	public boolean deleteById(int id) {
		Optional<Books> recBook = getBookById(id);
		if(recBook.isPresent())
		{
			booksRepository.delete(recBook.get());
			return true;
		}
		return false;
	}
	
	
}
