package com.ysl.poc.core.ports.in;

import com.ysl.poc.core.domain.User;

import java.util.UUID;

public interface FindUserUseCase {

    User execute(UUID id);
}
