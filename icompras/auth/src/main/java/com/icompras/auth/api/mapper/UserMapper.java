package com.icompras.auth.api.mapper;

import com.icompras.auth.api.dto.UserResponse;
import com.icompras.auth.domain.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);
}
