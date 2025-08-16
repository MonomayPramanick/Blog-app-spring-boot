package com.blog.boot.repositories;



import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.boot.model.Category;

public interface CategoryRepo extends JpaRepository<Category,Integer> {

}
