package com.ysl.poc.infra.api.mapper;

import com.ysl.poc.core.domain.User;
import com.ysl.poc.infra.api.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserApiMapper {

    UserResponse toResponse(User user);
}
