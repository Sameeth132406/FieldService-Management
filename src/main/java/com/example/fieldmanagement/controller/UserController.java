package com.example.fieldmanagement.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @GetMapping
    public ResponseEntity<List<Object>>getAllUsers(){
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Object> getTaskById(@PathVariable Long id){
        return ResponseEntity.notFound().build();
    }

}
