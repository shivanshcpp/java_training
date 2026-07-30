package com.coforge.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coforge.dao.BookDao;
import com.coforge.entities.Book;

@Service
public class BookService {

	BookDao dao;
	public List<Book> getAllBooks() {
		
		return dao.getAllBooks();
	}

}
