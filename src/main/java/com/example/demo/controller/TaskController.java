package com.example.demo.controller;

import com.example.demo.dto.TaskDto;
import com.example.demo.model.Task;
import com.example.demo.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping("/{userId}")
    public TaskDto create(@PathVariable("userId") Long userId, @RequestBody TaskDto dto) {
        return service.create(userId, dto);
    }

    @GetMapping("/{userId}")
    public List<Task> getUserTasks(@PathVariable("userId") Long userId) {
        return service.getUserTasks(userId);
    }

    @PutMapping("/{id}")
    public TaskDto update(@PathVariable("id") Long id, @RequestBody TaskDto dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/toggle/{id}")
    public String toggle(@PathVariable("id") Long id) {
        service.toggle(id);
        return "Toggled";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "Deleted";
    }
}
