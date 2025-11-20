package com.example.taskmanagementAPI.service;

import com.example.taskmanagementAPI.dto.TaskCreateRequest;
import com.example.taskmanagementAPI.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskCreateRequest request);

    List<TaskResponse> getAllTasks();

    TaskResponse getTaskById(Long id);

    TaskResponse updateTask(Long id, TaskCreateRequest request);

    void deleteTask(Long id);
}

