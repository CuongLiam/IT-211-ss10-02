package com.rk.bt2.service;

import com.rk.bt2.dto.AccountResponse;
import com.rk.bt2.dto.CreateAccountRequest;
import com.rk.bt2.entity.User;
import com.rk.bt2.entity.UserAccount;
import com.rk.bt2.repository.UserAccountRepository;
import com.rk.bt2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;

    private final UserAccountRepository userAccountRepository;

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {

        log.info(
                "Start create account: userId={}, balance={}",
                request.getUserId(),
                request.getBalance()
        );

        try {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Create account failed: user not found, userId={}", request.getUserId());
                        return new RuntimeException("User not found");
                    });

            UserAccount account = UserAccount.builder()
                    .user(user)
                    .balance(request.getBalance())
                    .build();

            UserAccount savedAccount = userAccountRepository.save(account);

            log.info(
                    "Create account successfully: accountId={}, userId={}, balance={}",
                    savedAccount.getId(),
                    savedAccount.getUser().getId(),
                    savedAccount.getBalance()
            );

            return AccountResponse.builder()
                    .id(savedAccount.getId())
                    .userId(savedAccount.getUser().getId())
                    .balance(savedAccount.getBalance())
                    .build();
        } catch (RuntimeException e) {
            if ("User not found".equals(e.getMessage())) {
                throw e;
            }

            log.error(
                    "System error while creating account: userId={}, balance={}",
                    request.getUserId(),
                    request.getBalance(),
                    e
            );

            throw e;
        }
    }
}
