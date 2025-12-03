package com.student.studentmgmt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.studentmgmt.model.User;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
public class UserController {
    // http://localhost:8080/api/search?name=parminder
    @GetMapping("/search")
    public String search(@RequestParam String name) {
        log.info("search() called with name = {}", name);
        return "searching for : " + name;
    }

    @GetMapping("/user/{id}")
    // http://localhost:8080/api/user/10
    public String getUser(@PathVariable int id) {
        log.info("search() called with id = {}", id);
        return "User ID: " + id;
    }

    @PostMapping("/user")
    public User create(@RequestBody User user) {
        log.info("create() called with user: name = {}, age = {}", user.getName(), user.getAge());
        return user;
    }

}
