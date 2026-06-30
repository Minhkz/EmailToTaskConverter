package com.myproject.service;

import com.myproject.model.Task;
import com.myproject.repository.TaskRepository;
import com.myproject.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;


    public void save(Task task) {
        taskRepository.save(task);
    }

    public Optional<Task>  findByGmailId(String gmailId) {
        return taskRepository.findByGmailId(gmailId);
    }

    @Transactional
    public void delete(String gmailId) {
        this.taskRepository.deleteByGmailId(gmailId);
    }

}
