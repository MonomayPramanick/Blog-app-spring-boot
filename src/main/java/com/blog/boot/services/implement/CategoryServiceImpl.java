package com.blog.boot.services.implement;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.boot.exceptions.ResourceNotFoundException;
import com.blog.boot.model.Category;
import com.blog.boot.payloads.CategoryDto;
import com.blog.boot.repositories.CategoryRepo;
import com.blog.boot.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final ModelMapper modelMapper;

	@Autowired
	private CategoryRepo categoryRepo;

    CategoryServiceImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
	
	@Override
	public CategoryDto createCategory(CategoryDto categorydto) {
		Category cat= this.modelMapper.map(categorydto,Category.class);
		Category add=this.categoryRepo.save(cat);
		return this.modelMapper.map(add, CategoryDto.class);
		
		
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categorydto, Integer categoryId) {
		Category cat=this.categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","Catogory Id", categoryId));
		cat.setCategoryTitle(categorydto.getCategoryTitle());
		cat.setCategoryDescription(categorydto.getCategoryDescription());
		Category updated=this.categoryRepo.save(cat);
		return this.modelMapper.map(updated, CategoryDto.class);
		
	}
	@Override
	public void DeleteCategory(Integer categoryId) {
		Category cat=this.categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","Catogory Id", categoryId));
					this.categoryRepo.deleteById(categoryId);;
		

	}

	@Override
	public CategoryDto getCategoryById(Integer categoryId) {
		Category cat=this.categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","Catogory Id", categoryId));
		return this.modelMapper.map(cat, CategoryDto.class);
	}

	@Override
	public List<CategoryDto> getAllCategory() {
		List<Category> cat=this.categoryRepo.findAll();
		
		List<CategoryDto>cdto=cat.stream().map((c)->
			this.modelMapper.map(c, CategoryDto.class)
		).collect(Collectors.toList());
		return cdto;
	}

}
