package com.dealership.repository;

import com.dealership.model.User;

public interface UserRepository {
    void save(User user);
    User findById(String userId);
}