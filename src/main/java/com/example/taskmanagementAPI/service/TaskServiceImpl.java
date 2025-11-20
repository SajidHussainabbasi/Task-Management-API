package com.example.taskmanagementAPI.service;

import com.example.taskmanagementAPI.dto.TaskCreateRequest;
import com.example.taskmanagementAPI.dto.TaskResponse;
import com.example.taskmanagementAPI.exception.TaskNotFoundException;
import com.example.taskmanagementAPI.mapper.TaskMapper;
import com.example.taskmanagementAPI.model.Task;
import com.example.taskmanagementAPI.model.User;
import com.example.taskmanagementAPI.repository.TaskRepository;
import com.example.taskmanagementAPI.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final UserRepository userRepository; // <-- Inject UserRepository

    @Override
    public TaskResponse createTask(TaskCreateRequest request) {
        validateTask(request);

        User user = null;
        if (request.getUserId() != null) {
            user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "User not found with id: " + request.getUserId()));
        }

        Task task = taskMapper.toEntity(request);
        task.setUser(user); // <-- Set the fully loaded User
        Task savedTask = taskRepository.save(task);

        return taskMapper.toResponse(savedTask);
    }

    @Override
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));

        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse updateTask(Long id, TaskCreateRequest request) {
        validateTask(request);

        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));

        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setDueDate(request.getDueDate());

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "User not found with id: " + request.getUserId()));
            existing.setUser(user);
        }

        Task updated = taskRepository.save(existing);
        return taskMapper.toResponse(updated);
    }

    @Override
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
    }

    private void validateTask(TaskCreateRequest request) {
        if (request.getTitle() == null || request.getTitle().length() < 3) {
            throw new IllegalArgumentException("Title must be at least 3 characters.");
        }
        if (request.getDueDate() == null || request.getDueDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Due date must be a future date.");
        }
    }
}
