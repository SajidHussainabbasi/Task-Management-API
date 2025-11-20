package com.example.taskmanagementAPI.dto;

import java.time.LocalDateTime;

public class TaskResponse {

    private Long id;
    private String title;
    private String description; // <-- ADD THIS
    private LocalDateTime dueDate;
    private String assignedUser;

    public TaskResponse() {}

    public TaskResponse(Long id, String title, String description,
                        LocalDateTime dueDate, String assignedUser) {
        this.id = id;
        this.title = title;
        this.description = description; // <-- ADD THIS
        this.dueDate = dueDate;
        this.assignedUser = assignedUser;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {         // <-- ADD THIS
        return description;
    }

    public void setDescription(String description) {   // <-- ADD THIS
        this.description = description;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public String getAssignedUser() {
        return assignedUser;
    }

    public void setAssignedUser(String assignedUser) {
        this.assignedUser = assignedUser;
    }
}

