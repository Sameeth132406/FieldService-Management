package com.example.fieldmanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @GetMapping("/{id}")
    public ResponseEntity<Object> getTaskById(@PathVariable Long id){
        return ResponseEntity.notFound().build();
    }
}
