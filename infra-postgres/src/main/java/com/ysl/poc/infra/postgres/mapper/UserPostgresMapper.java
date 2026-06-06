package com.ysl.poc.infra.postgres.mapper;

import com.ysl.poc.core.domain.User;
import com.ysl.poc.infra.postgres.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserPostgresMapper {

    UserEntity toEntity(User user);

    User toDomain(UserEntity entity);
}
