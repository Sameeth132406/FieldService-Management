package com.example.fieldmanagement.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.fieldmanagement.model.Task;
import com.example.fieldmanagement.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task savedTask = taskService.addTask(task);
        return ResponseEntity.ok(savedTask);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
    Task task = taskService.getTaskById(id);
    if (task == null) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Task not found with id " + id);
    }
    return ResponseEntity.ok(task);
}




    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
        @PathVariable Long id,
        @RequestParam String status) {

    Task updatedTask = taskService.updateTaskStatus(id, status);
    if (updatedTask == null) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(updatedTask);
}


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {
    return ResponseEntity.ok(taskService.getTasksByUser(userId));
}



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status) {
    List<Task> tasks = taskService.getTasksByStatus(status);
    if (tasks.isEmpty() ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(List.of());
    }
    
    return ResponseEntity.ok(tasks);
    }
    @GetMapping("/status")
    public ResponseEntity<String> getTasksByStatusWithoutParam() {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("No tasks found with status: UNKNOWN_STATUS");
}




}
