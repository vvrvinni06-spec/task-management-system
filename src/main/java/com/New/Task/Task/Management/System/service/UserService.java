package com.New.Task.Task.Management.System.service;

import com.New.Task.Task.Management.System.model.User;

public interface UserService {
    User register(User user);
    User findByUsername(String username);
    User findById(Long id);
}
