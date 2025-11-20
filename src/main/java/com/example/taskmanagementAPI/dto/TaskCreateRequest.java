package com.example.taskmanagementAPI.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class TaskCreateRequest {

    @NotBlank(message = "Title cannot be empty")
    @Size(min = 3, message = "Title must be at least 3 characters long")
    private String title;

    private String description; // <-- Added description field

    @Future(message = "Due date must be in the future")
    private LocalDateTime dueDate;

    private Long userId;

    public TaskCreateRequest() {}

    // ----------------- Getters & Setters -----------------
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }  // <-- getter for description
    public void setDescription(String description) { this.description = description; }  // <-- setter

    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
