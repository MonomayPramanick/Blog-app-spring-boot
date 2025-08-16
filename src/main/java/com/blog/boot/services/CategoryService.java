package com.blog.boot.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.blog.boot.payloads.CategoryDto;

public interface CategoryService {

	CategoryDto createCategory(CategoryDto categorydto);
	
	CategoryDto updateCategory(CategoryDto categorydto,Integer categoryId);
	
	void DeleteCategory(Integer categoryId);
	
	CategoryDto getCategoryById(Integer categoryId);
	
	List<CategoryDto>  getAllCategory();
	
	
	
}
