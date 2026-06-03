package com.rk.bt2.controller;

import com.rk.bt2.dto.CreateUserRequest;
import com.rk.bt2.dto.UserResponse;
import com.rk.bt2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponse createUser(
            @Valid @RequestBody CreateUserRequest request
    ) {

        log.info(
                "Received create user request: username={}, email={}",
                request.getUsername(),
                request.getEmail()
        );

        return userService.createUser(request);
    }
}
