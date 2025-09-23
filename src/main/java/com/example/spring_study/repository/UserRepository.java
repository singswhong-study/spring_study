package com.example.spring_study.repository;

import com.example.spring_study.domain.User;

public interface UserRepository {

    User findById(Long id);
    void save(User user);
}
