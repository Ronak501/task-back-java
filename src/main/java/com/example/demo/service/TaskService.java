package com.example.demo.service;

import com.example.demo.dto.TaskDto;
import com.example.demo.model.Task;
import com.example.demo.model.User;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskDto create(Long userId, TaskDto dto) {
        User user = userRepo.findById(userId).orElseThrow();

        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .completed(false)
                .user(user)
                .build();

        taskRepo.save(task);

        dto.setId(task.getId());
        return dto;
    }

    public List<Task> getUserTasks(Long userId) {
        return taskRepo.findByUserId(userId);
    }

    public TaskDto update(Long id, TaskDto dto) {
        Task task = taskRepo.findById(id).orElseThrow();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

        taskRepo.save(task);

        return dto;
    }

    public void toggle(Long id) {
        Task task = taskRepo.findById(id).orElseThrow();
        task.setCompleted(!task.getCompleted());
        taskRepo.save(task);
    }

    public void delete(Long id) {
        taskRepo.deleteById(id);
    }
}
