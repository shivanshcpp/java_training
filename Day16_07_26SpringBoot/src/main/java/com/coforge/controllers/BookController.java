package com.coforge.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.entities.Book;
import com.coforge.service.BookService;

@RestController
public class BookController {
	
	BookService service;

	@GetMapping("/books")
	public List<Book> getAllBooks(){
		return service.getAllBooks();
	}
}
