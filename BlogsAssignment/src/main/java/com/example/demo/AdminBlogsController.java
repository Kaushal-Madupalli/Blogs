package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Blog;
import com.example.demo.service.BlogService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/admin/blogs")
@SecurityRequirement(name = "basicAuth")
public class AdminBlogsController {
	@Autowired
	BlogService blogservice;
	@DeleteMapping("/delete")
	public String deleteBlog(@RequestParam("id") int id)
	{
		return blogservice.removeBlog(id);
	}
	
	
	@PostMapping("/add")
	public void addBlog(@RequestBody Blog blog)
	{
		blogservice.addBlog(blog);
	}
	
	@PutMapping("/update")
	public void updateBlog(@RequestBody Blog blog)
	{
		blogservice.updateBlog(blog);
	}
}
