package com.ysl.poc.core.usecase;

import com.ysl.poc.core.domain.User;
import com.ysl.poc.core.ports.in.FindUserUseCase;
import com.ysl.poc.core.ports.out.UserRepositoryPort;
import jakarta.inject.Named;

import java.util.UUID;

@Named
public class FindUserUseCaseImpl implements FindUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public FindUserUseCaseImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User execute(UUID id) {
        return userRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));
    }
}
