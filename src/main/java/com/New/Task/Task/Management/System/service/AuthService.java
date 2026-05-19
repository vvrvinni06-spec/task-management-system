package com.New.Task.Task.Management.System.service;

import com.New.Task.Task.Management.System.dto.AuthResponse;
import com.New.Task.Task.Management.System.dto.LoginRequest;

public interface AuthService {
    AuthResponse authenticate(LoginRequest request);
}
