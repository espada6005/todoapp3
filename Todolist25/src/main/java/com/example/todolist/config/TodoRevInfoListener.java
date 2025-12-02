package com.example.todolist.config;

import org.hibernate.envers.RevisionListener;
import org.springframework.context.annotation.Configuration;

import com.example.todolist.entity.TodoRevInfo;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class TodoRevInfoListener implements RevisionListener {
    private final HttpSession session;

    @Override
    public void newRevision(Object revisionEntity) {
        TodoRevInfo todoRevInfo = (TodoRevInfo) revisionEntity;
        
        Integer accountId = (Integer) session.getAttribute("accountId");
        if (accountId == null) {
            todoRevInfo.setOpId(null);

        } else {
            todoRevInfo.setOpId("" + accountId);
        }
    }
}
