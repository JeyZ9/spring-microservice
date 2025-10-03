package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepo;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserRepo repo;

    @GetMapping
    public Iterable<User> listAll() {
        return repo.findAll();
    }

    @PostMapping
    public boolean create(
            @RequestBody User user) {
        repo.save(user);
        return true;
    }

    @GetMapping("/{email}")
    public List<User> listByEmail(
            @PathVariable String email) {
        return repo.findByEmail(email);
    }

    @GetMapping("/byEmail")
    public Page<User> findByEmail(
            @RequestParam String email,
            Pageable page) {
        return repo.findByEmail(email, page);
    }
}
