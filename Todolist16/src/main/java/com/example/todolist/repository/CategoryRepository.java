package com.example.todolist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todolist.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
	List<Category> findAllByOrderById();
}
