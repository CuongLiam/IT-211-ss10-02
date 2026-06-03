package com.rk.bt2.service;

import com.rk.bt2.dto.CreateUserRequest;
import com.rk.bt2.dto.UserResponse;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);
}
