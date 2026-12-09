package com.siddu.Blogging.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siddu.Blogging.ExceptionHandling.BlogNotFoundException;
import com.siddu.Blogging.model.Blogging;
import com.siddu.Blogging.repository.BloggingRepo;

@Service
public class BloggingServiceImpl implements BloggingService{
	
	@Autowired
	BloggingRepo bloggingRepo;

	@Override
	public Blogging createBlog(Blogging blog) {
		return bloggingRepo.save(blog);
	}

	@Override
	public List<Blogging> getAllBlogs() {
		return bloggingRepo.findAll();
	}

	@Override
	public Blogging getBlogById(Integer id) {
		return bloggingRepo.findById(id) .orElseThrow(() ->
        new BlogNotFoundException(
                "Expense not found with ID: " + id
            )
        );

	}

	@Override
	public Blogging updateBlogById(Blogging blog,Integer id) {
		
		Blogging blogDataFromDB=getBlogById(id);
		
		blogDataFromDB.setAuthor(blog.getAuthor());
		blogDataFromDB.setCategory(blog.getCategory());
		blogDataFromDB.setContent(blog.getContent());
		blogDataFromDB.setTitle(blog.getTitle());
		
		return bloggingRepo.save(blogDataFromDB);
		
	}

	@Override
	public void deleteBlogById(Integer id) {
		bloggingRepo.deleteById(id);
	}

	@Override
	public Blogging getBycategory(String category) {
		return bloggingRepo.findBycategory(category);
	}

	@Override
	public Blogging updateBlogByIdOne(Blogging blog, Integer id) {
		Blogging blogDataFromDB=getBlogById(id);
		
		blogDataFromDB.setCategory(blog.getCategory());
		
		return bloggingRepo.save(blogDataFromDB);
	}
	
	

}
