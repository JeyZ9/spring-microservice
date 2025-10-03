package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.model.User;
import java.util.List;

public interface UserRepo extends CrudRepository<User, Integer> {

    List<User> findByEmail(String email);

    Page<User> findByEmail(String email, Pageable page);
}
