package com.example.fieldmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fieldmanagement.model.TaskAssignment;
import com.example.fieldmanagement.service.TaskAssignmentService;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    @Autowired
    private TaskAssignmentService taskAssignmentService;
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskAssignment>> getAssignmentsByUser(@PathVariable Long userId) {

    List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUser(userId);

    if (assignments.isEmpty()) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.ok(assignments);
    }

}



