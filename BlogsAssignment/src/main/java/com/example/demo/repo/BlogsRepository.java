package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Blog;

public interface BlogsRepository extends JpaRepository<Blog,Integer> {

}
