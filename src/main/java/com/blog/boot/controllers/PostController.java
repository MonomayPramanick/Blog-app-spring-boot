package com.blog.boot.controllers;
import java.awt.PageAttributes.MediaType;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.blog.boot.config.AppConstants;
import com.blog.boot.model.Post;
import com.blog.boot.payloads.ApiResponse;
import com.blog.boot.payloads.CategoryDto;
import com.blog.boot.payloads.PostDto;
import com.blog.boot.payloads.PostResponse;
import com.blog.boot.services.FileService;
import com.blog.boot.services.PostService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/")
public class PostController {

	@Autowired
    private  ModelMapper modelMapper;

	@Autowired
	private PostService postservice;

	@Autowired
	private FileService fileservice;
    
	@Value("${project.image}")
	private String path;
	
	@PostMapping("/user/{userId}/category/{categoryId}/posts")
	
	public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto,
											@PathVariable("userId") Integer userId,
											@PathVariable("categoryId") Integer categoryId){
		PostDto createPost=this.postservice.createPost(postDto, userId, categoryId);
		return new ResponseEntity<PostDto>(createPost,HttpStatus.CREATED);
	}
	
	@GetMapping("/user/{userId}/posts")
	public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable("userId") Integer userId){
		List<PostDto>posts=this.postservice.getPostByUser(userId);
		return new ResponseEntity<List<PostDto>>(posts,HttpStatus.CREATED);
	}
	
	@GetMapping("/categories/{categoryId}/posts")
	public ResponseEntity<List<PostDto>> getPostsByCategory(@PathVariable("categoryId") Integer categoryId){
		List<PostDto>posts=this.postservice.getPostByCategory(categoryId);
		return new ResponseEntity<List<PostDto>>(posts,HttpStatus.CREATED);
	}
	
	@GetMapping("/posts")
	public ResponseEntity<PostResponse> getAllPost(@RequestParam(value="pageNumber",defaultValue=AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,@RequestParam(value="pageSize",defaultValue=AppConstants.PAGE_SIZE, required = false) Integer pageSize,
													@RequestParam(value="sortBy",defaultValue = AppConstants.SORT_BY,required = false) String sortBy,
													@RequestParam(value="sortDir",defaultValue=AppConstants.SORT_DIR,required=false)String sortDir){
		PostResponse allPost=this.postservice.getAllPost(pageNumber,pageSize,sortBy,sortDir);
		return new ResponseEntity<PostResponse>(allPost,HttpStatus.CREATED);
	}
	
	@GetMapping("/posts/{postId}")
	public ResponseEntity<PostDto> getPostById(@PathVariable("postId") Integer postId){
		PostDto post=this.postservice.getPostById(postId);
		return new ResponseEntity<PostDto>(post,HttpStatus.OK);

	}
	
	@DeleteMapping("/posts/{postId}")
	public ApiResponse DeletePostById(@PathVariable("postId") Integer postId){
		this.postservice.deletePost(postId);
		return new ApiResponse("Deleted",true);
	}
	

	@PutMapping("/posts/{postId}")
	public ResponseEntity<PostDto> UpdatePostById(@RequestBody PostDto postDto,@PathVariable("postId") Integer postId){
		PostDto updated=this.postservice.updatePost(postDto, postId);
		return new ResponseEntity<PostDto>(updated,HttpStatus.OK);
	}
	
	@GetMapping("/posts/search/{keywords}")
	public ResponseEntity<List<PostDto>> searchPostByTitle(
			@PathVariable("keywords") String keywords){
		
		List<PostDto>result= this.postservice.searchPost(keywords);
		return new ResponseEntity<List<PostDto>>(result,HttpStatus.OK);
	}
	
	
	@PostMapping("/posts/image/upload/{postId}")
	public ResponseEntity<PostDto> uploadPostImage(@RequestParam("image") MultipartFile image,@PathVariable("postId") Integer postId) throws IOException{
		PostDto postdto=this.postservice.getPostById(postId);
		String filename=this.fileservice.uploadImage(path, image);
		postdto.setImageName(filename);
		PostDto updatepost=this.postservice.updatePost(postdto, postId);
		return new ResponseEntity<PostDto>(updatepost,HttpStatus.OK);
	}
	
	@GetMapping(value = "posts/image/{imageName}", produces = org.springframework.http.MediaType.IMAGE_JPEG_VALUE)
	public void downloadImage(
	        @PathVariable("imageName") String imageName,
	        HttpServletResponse response) throws IOException {

	    // Get the image as InputStream
	    InputStream resource = this.fileservice.getResource(path, imageName);

	    // Set content type
	    response.setContentType(org.springframework.http.MediaType.IMAGE_JPEG_VALUE);

	    // Copy stream to response output
	    org.springframework.util.StreamUtils.copy(resource, response.getOutputStream());
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
