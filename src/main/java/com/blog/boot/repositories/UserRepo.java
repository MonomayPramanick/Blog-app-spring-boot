package com.blog.boot.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.boot.model.User;

public interface UserRepo extends JpaRepository<User,Integer>{

	Optional<User> findByEmail(String email);

}
