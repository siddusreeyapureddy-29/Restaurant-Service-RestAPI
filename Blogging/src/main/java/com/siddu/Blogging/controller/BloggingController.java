package com.siddu.Blogging.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siddu.Blogging.model.Blogging;
import com.siddu.Blogging.service.BloggingService;

@RestController
@RequestMapping("/blogging")
public class BloggingController {
	
	@Autowired
	BloggingService bloggingService;
	
	@GetMapping("/wel")
	String hello() {
		return "Welcome to spring boot";
	}
	
	@PostMapping("/crBlog")
	Blogging createBlog(@RequestBody  Blogging b) {
		return bloggingService.createBlog(b);
	}
	
	@GetMapping("/getBlog")
	List<Blogging> getAllBlogs(Integer id){
		return bloggingService.getAllBlogs();
	}
	
	@GetMapping("/getBlogById/{id}")
	Blogging getBlogById(@PathVariable Integer id) {
		return bloggingService.getBlogById(id);
	}
	
	@DeleteMapping("/deleteById/{id}")
	String deleteBlogById(@PathVariable Integer id) {
		bloggingService.deleteBlogById(id);
		return "Blog is deleted successfully of id is:"+id;
	}
	
	@PutMapping("/UpdateById/{id}")
	Blogging updateById(@RequestBody Blogging blog,@PathVariable Integer id) {
		return bloggingService.updateBlogById(blog, id);
	}
	
	@GetMapping("/getByCategory/{category}")
	Blogging getByCategory(@PathVariable String category) {
		return bloggingService.getBycategory(category);
	}
	
	@PatchMapping("/UpdateOne/{id}")
	Blogging updateBlogByIdOne(@RequestBody Blogging blog,@PathVariable Integer id) {
		return bloggingService.updateBlogByIdOne(blog, id);
	}

}
