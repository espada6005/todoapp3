package com.example.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todolist.entity.Groups;

public interface GroupsRepository extends JpaRepository<Groups, Integer> {

}
