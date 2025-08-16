package com.blog.boot.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.blog.boot.payloads.ApiResponse;
import com.blog.boot.payloads.CategoryDto;
import com.blog.boot.services.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	
	@Autowired
	private CategoryService categoryservice;
	
	@PostMapping("/")
	public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto catedto){
		CategoryDto create=this.categoryservice.createCategory(catedto);
		return new ResponseEntity<>(create,HttpStatus.CREATED);
	}
	
	@PutMapping("/{catId}")
	public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto catedto,@PathVariable("catId") Integer catId){
		CategoryDto create=this.categoryservice.updateCategory(catedto,catId);
		return new ResponseEntity<>(create,HttpStatus.OK);
	}
	
	@DeleteMapping("/{catId}")
	public ResponseEntity<ApiResponse> deleteCategory( @PathVariable("catId") Integer catId){
		this.categoryservice.DeleteCategory(catId);
		return new ResponseEntity<>(new ApiResponse("Category is deleted success", false),HttpStatus.OK);
	}
	
	@GetMapping("/{catId}")
	public ResponseEntity<CategoryDto> GetCategoryByID( @PathVariable("catId") Integer catId){
		CategoryDto create=this.categoryservice.getCategoryById(catId);
		return new ResponseEntity<>(create,HttpStatus.OK);
	}
	
	
	@GetMapping("/")
	public ResponseEntity<List<CategoryDto>> GetCategory(){
		List<CategoryDto>cat=this.categoryservice.getAllCategory();
		return new ResponseEntity<>(cat,HttpStatus.OK);
	}

	
	
	
	
}
