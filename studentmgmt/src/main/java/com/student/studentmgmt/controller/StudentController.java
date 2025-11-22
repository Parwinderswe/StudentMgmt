package com.student.studentmgmt.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.studentmgmt.model.Student;
import com.student.studentmgmt.service.StudentService;

import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    // CREATE
    @PostMapping
    public Student create(@RequestBody Student s) {
        return service.create(s);
    }

    // READ ONE
    @GetMapping("/{id}")
    public Student get(@PathVariable String id) {
        return service.get(id);
    }

    // READ ALL
    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student update(
        @PathVariable String id, 
        @RequestBody Student s) {
        return service.update(id, s);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Deleted: " + id;
    }
}
