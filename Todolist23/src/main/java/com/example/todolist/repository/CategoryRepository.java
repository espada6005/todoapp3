package com.example.todolist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todolist.entity.Category;
import com.example.todolist.entity.CategoryKey;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

	// localeで検索 → codeの昇順(小 → 大)
	List<Category> findByPkey_localeOrderByPkey_code(String locale);

	// code,localeで検索 → 1件なのでOrderBy不要
	Category findByPkey(CategoryKey categoryKey);

}
