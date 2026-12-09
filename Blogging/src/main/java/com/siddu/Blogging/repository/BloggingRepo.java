package com.siddu.Blogging.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.siddu.Blogging.model.Blogging;

@Repository
public interface BloggingRepo extends JpaRepository<Blogging, Integer>{
	Blogging findBycategory(String category);
}
