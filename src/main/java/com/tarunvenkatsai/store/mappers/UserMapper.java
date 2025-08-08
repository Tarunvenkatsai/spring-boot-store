package com.tarunvenkatsai.store.mappers;

import com.tarunvenkatsai.store.dtos.RegisterUserRequest;
import com.tarunvenkatsai.store.dtos.UpdatePasswordRequest;
import com.tarunvenkatsai.store.dtos.UpdateUserRequest;
import com.tarunvenkatsai.store.dtos.UserDto;
import com.tarunvenkatsai.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
//    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")

    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
    void update(UpdateUserRequest request, @MappingTarget User user);
}
