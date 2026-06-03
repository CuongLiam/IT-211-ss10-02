package com.rk.bt2.service;

import com.rk.bt2.dto.AccountResponse;
import com.rk.bt2.dto.CreateAccountRequest;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);
}
