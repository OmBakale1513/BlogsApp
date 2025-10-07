package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repo.Blogs;
import com.example.demo.repo.BlogsRepository;

@Service
public class BlogsService {
	@Autowired
	private BlogsRepository blogRepository;
	
	
	public List<Blogs>getall(){
		return blogRepository.findAll();
				
	}
	
	public Blogs addblogs(Blogs blogs) {
		return blogRepository.save(blogs);
	}
	
	public void deleteAll() {
		blogRepository.deleteAll();

	}
	public Blogs getById(Long id) {
		return blogRepository.getById(id);
	}
	
	public void deleteById(Long id) {
		blogRepository.deleteById(id);
	}	
	
	}


