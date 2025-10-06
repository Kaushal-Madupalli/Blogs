package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.model.Blog;
import com.example.demo.repo.BlogsRepository;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class BlogService{
	@Autowired
	BlogsRepository blogsRepository;
	
	public List<Blog> getAllBlogs()
	{
		return blogsRepository.findAll();		
	}
	
	public void addBlog( Blog blog)
	{
		blogsRepository.save(blog);
	}
	
	public String removeBlog( int id)
	{
		Optional<Blog> temp=blogsRepository.findById(id);
		if(temp.isEmpty())
		{
			return "no blog with that id is present";
		}
		blogsRepository.deleteById(id);
		return "successfully deleted";
	}
	
	public void updateBlog(Blog blog)
	{
		blogsRepository.save(blog);
		return;
	}

}
