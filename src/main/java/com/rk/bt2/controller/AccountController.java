package com.rk.bt2.controller;

import com.rk.bt2.dto.AccountResponse;
import com.rk.bt2.dto.CreateAccountRequest;
import com.rk.bt2.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public AccountResponse createAccount(
            @Valid @RequestBody CreateAccountRequest request
    ) {

        log.info(
                "Received create account request: userId={}, balance={}",
                request.getUserId(),
                request.getBalance()
        );

        return accountService.createAccount(request);
    }
}
