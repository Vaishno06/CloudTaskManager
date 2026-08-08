package com.vaishno.cloudtaskmanager.service;

import com.cloudant.client.api.Database;
import com.vaishno.cloudtaskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final Database database;

    public TaskService(Database database) {
        this.database = database;
    }

    public Task addTask(Task task) {
        database.save(task);
        return task;
    }

    public List<Task> getAllTasks() throws IOException {
        return database.getAllDocsRequestBuilder()
                .includeDocs(true)
                .build()
                .getResponse()
                .getDocsAs(Task.class);
    }

    public List<Task> searchTasks(String query) throws IOException {

        List<Task> allTasks = getAllTasks();

        String searchText = query.toLowerCase();

        return allTasks.stream()
                .filter(task ->
                        (task.getTitle() != null &&
                                task.getTitle().toLowerCase().contains(searchText))
                                ||
                                (task.getDescription() != null &&
                                        task.getDescription().toLowerCase().contains(searchText))
                )
                .collect(Collectors.toList());
    }

    public void deleteTask(String id) throws IOException {
        Task task = database.find(Task.class, id);
        database.remove(task);
    }

    public Task updateTask(String id) throws IOException {
        Task task = database.find(Task.class, id);

        task.setCompleted(!task.isCompleted());

        database.update(task);

        return task;
    }

    public Task editTask(String id, Task updatedTask) throws IOException {

        Task task = database.find(Task.class, id);

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());

        database.update(task);

        return task;
    }
}