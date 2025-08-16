package com.blog.boot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.boot.model.Comment;

public interface CommentRepo extends JpaRepository<Comment,Integer>{

}
