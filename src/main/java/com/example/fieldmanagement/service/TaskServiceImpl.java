package com.example.fieldmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fieldmanagement.model.Task;
import com.example.fieldmanagement.repository.TaskRepository; 

import jakarta.annotation.*;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task addTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    @Override
    public Task updateTaskStatus(Long id, String status) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task != null) {
            task.setStatus(status);
            return taskRepository.save(task);
        }
        return null;
    }

    @Override
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findTasksByUserId(userId);
    } 

    @PostConstruct
    public void preloadTask() {
    if (taskRepository.count() == 0) {
        Task task = new Task();
        task.setTitle("Sample Task");
        task.setDescription("This is a test task");
        task.setPriority("MEDIUM");
        task.setStatus("OPEN");
        task.setUserId(1L);
        taskRepository.save(task);
    }
}



    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    @Override
    public List<Task> getTasksByStatus(String status) {
    return taskRepository.findByStatus(status);
}


}
