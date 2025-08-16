package com.blog.boot.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.boot.model.Category;
import com.blog.boot.model.Post;
import com.blog.boot.model.User;

public interface PostRepo extends JpaRepository<Post, Integer> {

	List<Post>findByUser(User user);
	List<Post>findByCategory(Category category);
	List<Post>findByTitleContaining(String title);
	
}
