package com.example.fieldmanagement.service;

import java.util.List;

import com.example.fieldmanagement.model.TaskAssignment;

public interface TaskAssignmentService {
    List<TaskAssignment> getAssignmentsByUser(Long userId);
}
