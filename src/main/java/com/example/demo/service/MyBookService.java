package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.enitity.MyBookList;
import com.example.demo.repository.MyBookRepository;

@Service
public class MyBookService {

	@Autowired
	private MyBookRepository mybook;
	public void saveMyBooks(MyBookList book) {
		mybook.save(book);
	}
	
	public List<MyBookList> getAllMyBooks() {
		return mybook.findAll();
	}
	
	public void deleteByID(int id) {
		mybook.deleteById(id);
	}
}
