package com.example.todolist.entity;

import org.hibernate.envers.DefaultRevisionEntity;
import org.hibernate.envers.RevisionEntity;

import com.example.todolist.config.TodoRevInfoListener;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@RevisionEntity(TodoRevInfoListener.class)
@Data
@EqualsAndHashCode(callSuper = false)
public class TodoRevInfo extends DefaultRevisionEntity {

    private static final long serialVersionUID = 1L;
    private String opId;

}

