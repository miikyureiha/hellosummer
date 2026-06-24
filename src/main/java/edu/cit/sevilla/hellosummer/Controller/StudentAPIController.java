package edu.cit.sevilla.hellosummer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentAPIController {

    @GetMapping
    public ResponseEntity<?> getAllStudents(){
        return ResponseEntity.ok("All Students returned.");
    }

    @PostMapping
    public ResponseEntity<?> postStudent(){
        return ResponseEntity.ok("Student Record saved.");
    }
}
