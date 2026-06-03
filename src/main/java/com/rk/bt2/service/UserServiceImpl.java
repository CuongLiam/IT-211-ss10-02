package com.rk.bt2.service;

import com.rk.bt2.dto.CreateUserRequest;
import com.rk.bt2.dto.UserResponse;
import com.rk.bt2.entity.User;
import com.rk.bt2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        log.info(
                "Start create user: username={}, email={}",
                request.getUsername(),
                request.getEmail()
        );

        try {
            User user = User.builder()
                    .username(request.getUsername())
                    .email(request.getEmail())
                    .build();

            User savedUser = userRepository.save(user);

            log.info(
                    "Create user successfully: userId={}, username={}, email={}",
                    savedUser.getId(),
                    savedUser.getUsername(),
                    savedUser.getEmail()
            );

            return UserResponse.builder()
                    .id(savedUser.getId())
                    .username(savedUser.getUsername())
                    .email(savedUser.getEmail())
                    .build();
        } catch (Exception e) {
            log.error(
                    "System error while creating user: username={}, email={}",
                    request.getUsername(),
                    request.getEmail(),
                    e
            );

            throw e;
        }
    }
}
