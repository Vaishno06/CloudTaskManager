package com.vaishno.cloudtaskmanager.controller;

import com.vaishno.cloudtaskmanager.model.Task;
import com.vaishno.cloudtaskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return taskService.addTask(task);
    }

    @GetMapping
    public List<Task> getAllTasks() throws IOException {
        return taskService.getAllTasks();
    }

    @GetMapping("/search")
    public List<Task> searchTasks(@RequestParam String query) throws IOException {
        return taskService.searchTasks(query);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) throws IOException {
        taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable String id) throws IOException {
        return taskService.updateTask(id);
    }

    @PutMapping("/edit/{id}")
    public Task editTask(@PathVariable String id,
                         @RequestBody Task task) throws IOException {
        return taskService.editTask(id, task);
    }
}
