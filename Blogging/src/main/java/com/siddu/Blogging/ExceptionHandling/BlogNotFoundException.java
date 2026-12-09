package com.siddu.Blogging.ExceptionHandling;

public class BlogNotFoundException extends RuntimeException {
	public BlogNotFoundException(String message) {
		super(message);
	}

}
