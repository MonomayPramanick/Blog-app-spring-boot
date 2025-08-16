package com.blog.boot.payloads;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.blog.boot.model.Category;
import com.blog.boot.model.Comment;
import com.blog.boot.model.User;

import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostDto {

	private Integer postId;
	private String title;
	private String content;
	private String imageName;
	
	private Date addedDate;
	private CategoryDto category;
	
	
	private UserDto user;
	
	private Set<CommentDto> comments=new HashSet<>();
	
	
}
