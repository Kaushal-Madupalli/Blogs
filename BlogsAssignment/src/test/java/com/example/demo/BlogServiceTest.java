package com.example.demo;



import com.example.demo.model.Blog;
import com.example.demo.repo.BlogsRepository;
import com.example.demo.service.BlogService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BlogServiceTest {

    @Mock
    private BlogsRepository blogsRepository;

    @InjectMocks
    private BlogService blogService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ✅ Test getAllBlogs()
    @Test
    void testGetAllBlogs() {
        Blog blog1 = new Blog();
        blog1.setId(1);
        blog1.setName("First Blog");
        blog1.setBody("This is the first blog");

        Blog blog2 = new Blog();
        blog2.setId(2);
        blog2.setName("Second Blog");
        blog2.setBody("This is the second blog");

        when(blogsRepository.findAll()).thenReturn(Arrays.asList(blog1, blog2));

        List<Blog> blogs = blogService.getAllBlogs();

        assertEquals(2, blogs.size());
        assertEquals("First Blog", blogs.get(0).getName());
        assertEquals("Second Blog", blogs.get(1).getName());
        verify(blogsRepository, times(1)).findAll();
    }

    // ✅ Test addBlog()
    @Test
    void testAddBlog() {
        Blog blog = new Blog();
        blog.setId(1);
        blog.setName("New Blog");
        blog.setBody("This is a new blog");

        blogService.addBlog(blog);

        verify(blogsRepository, times(1)).save(blog);
    }

    // ✅ Test removeBlog() - blog exists
    @Test
    void testRemoveBlog_WhenExists() {
        Blog blog = new Blog();
        blog.setId(1);
        blog.setName("Blog to delete");
        blog.setBody("This blog will be deleted");

        when(blogsRepository.findById(1)).thenReturn(Optional.of(blog));

        String result = blogService.removeBlog(1);

        assertEquals("successfully deleted", result);
        verify(blogsRepository, times(1)).deleteById(1);
    }

    // ✅ Test removeBlog() - blog does not exist
    @Test
    void testRemoveBlog_WhenNotExists() {
        when(blogsRepository.findById(99)).thenReturn(Optional.empty());

        String result = blogService.removeBlog(99);

        assertEquals("no blog with that id is present", result);
        verify(blogsRepository, never()).deleteById(anyInt());
    }

    // ✅ Test updateBlog()
    @Test
    void testUpdateBlog() {
        Blog blog = new Blog();
        blog.setId(1);
        blog.setName("Updated Blog");
        blog.setBody("Updated content");

        blogService.updateBlog(blog);

        verify(blogsRepository, times(1)).save(blog);
    }
}