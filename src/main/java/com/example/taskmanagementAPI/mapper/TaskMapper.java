package com.example.taskmanagementAPI.mapper;

import com.example.taskmanagementAPI.dto.TaskCreateRequest;
import com.example.taskmanagementAPI.dto.TaskResponse;
import com.example.taskmanagementAPI.model.Task;
import com.example.taskmanagementAPI.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    // Convert TaskCreateRequest → Task Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", source = "userId", qualifiedByName = "mapUserFromId")
    Task toEntity(TaskCreateRequest request);

    // Convert Task Entity → TaskResponse DTO
    @Mapping(target = "assignedUser", source = "user.username")
    @Mapping(target = "description", source = "description")
    TaskResponse toResponse(Task task);

    // Helper: convert Long userId → User object
    @Named("mapUserFromId")
    default User mapUserFromId(Long userId) {
        if (userId == null) return null;

        User user = new User();
        user.setId(userId);
        return user;
    }
}

