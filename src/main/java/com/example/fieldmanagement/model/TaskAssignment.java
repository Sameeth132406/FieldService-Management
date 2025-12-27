package com.example.fieldmanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class TaskAssignment {
    @Id
    private Long id;
    private Long userId;
    private Long taskId;
    
    public TaskAssignment() {

    }
    public Long getId() {
        return id;
    }public void setId(Long id){
        this.id=id;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId){
        this.userId=userId;
    }
    public Long getTask() {
        return taskId;
    }
    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
    
}
