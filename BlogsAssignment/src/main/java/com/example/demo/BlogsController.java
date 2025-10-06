package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Blog;
import com.example.demo.service.BlogService;

@RestController
@RequestMapping("/blogs")
public class BlogsController {
	@Autowired
	BlogService blogservice;
	
	@GetMapping
	public List<Blog> getBlogs()
	{
		return blogservice.getAllBlogs();
	}
	
	
	
}
