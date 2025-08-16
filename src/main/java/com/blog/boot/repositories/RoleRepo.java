package com.blog.boot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.boot.model.Role;

public interface RoleRepo extends JpaRepository<Role, Integer>{

	
}
