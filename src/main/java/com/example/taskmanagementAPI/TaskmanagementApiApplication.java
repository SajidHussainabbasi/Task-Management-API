package com.example.taskmanagementAPI;

import com.example.taskmanagementAPI.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class TaskmanagementApiApplication implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public static void main(String[] args) {
        SpringApplication.run(TaskmanagementApiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Test database connection by counting tasks
        long count = taskRepository.count();
        System.out.println("✅ Application started successfully!");
        System.out.println("✅ Connected to database! Total tasks: " + count);
    }
}
