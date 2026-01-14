package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {


    @Autowired
    private TaskRepository taskRepository;

    // READ - Get all tasks
    @GetMapping
    public List<Task> getTasks(
            @RequestParam String role,
            @RequestParam String username,
            @RequestParam String department
    ) {

        if ("ADMIN".equals(role)) {
            return taskRepository.findAll();
        }

        if ("MANAGER".equals(role)) {
            return taskRepository.findByDepartment(department);
        }

        // USER
        return taskRepository.findByCreatedBy(username);
    }


    // CREATE - Add new task
    @PostMapping
    public Task createTask(@RequestBody Task task,
                        @RequestParam String username,
                        @RequestParam String department) {

        task.setCreatedBy(username);
        task.setDepartment(department);

        return taskRepository.save(task);
    }

    // UPDATE - Update existing task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        Task existingTask = taskRepository.findById(id).orElseThrow();
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        return taskRepository.save(existingTask);
    }

    // DELETE - Delete task
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}
