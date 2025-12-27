package com.example.fieldmanagement.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Comment {
    @Id
    private Long id;
    private String message;

    public Comment(){

    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id=id;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message =  message;
    }
    
}