package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repo.Blogs;
import com.example.demo.service.BlogsService;

import exception.BlogNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/blogs")
@Tag(name = "Blogs", description = "Blog management operations")
public class BlogsController {

    @Autowired
    private BlogsService blogsService;

    @PostMapping("/addblogs")
    public Blogs addblogs(@RequestBody @Valid Blogs blogs) {
        return blogsService.addblogs(blogs);
    }

    @GetMapping()
    public List<Blogs> getBlogs() {
        return blogsService.getall();
    }


    @GetMapping("/{id}")
    public Blogs getById(@PathVariable("id") Long id) {
        Blogs blog = blogsService.getById(id);
        if (blog == null) {
            throw new BlogNotFoundException("Blog with ID " + id + " not found");
        }
        return blog;
    }


    @DeleteMapping()
    public void delete() {
        blogsService.deleteAll();
    }
    
    @DeleteMapping("/{id}")
    public void deleteId(@PathVariable("id") Long id) {
    	blogsService.deleteById(id);
    }
    
    
    
    
}
