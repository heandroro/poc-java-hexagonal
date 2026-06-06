package com.ysl.poc.core.ports.in;

import com.ysl.poc.core.domain.User;

public interface CreateUserUseCase {

    User execute(String name, String email);
}
