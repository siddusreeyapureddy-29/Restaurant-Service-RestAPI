package com.siddu.Blogging.service;

import java.util.List;


import com.siddu.Blogging.model.Blogging;


public interface BloggingService {
	
	public abstract Blogging createBlog(Blogging blog);
	
	List<Blogging> getAllBlogs();
	
	Blogging getBlogById(Integer id);
	
	Blogging updateBlogById(Blogging blog,Integer id);
	
	void deleteBlogById(Integer id);
	
	Blogging getBycategory(String category);

	Blogging updateBlogByIdOne(Blogging blog,Integer id);

	
}
