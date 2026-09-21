package org.tech.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tech.dto.request.CreateUserAppRequest;
import org.tech.dto.response.UserAppResponse;
import org.tech.entity.UserApp;

@Mapper(componentModel = "spring")
public interface UserAppMapper {

    UserAppResponse toResponse(UserApp userApp);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", constant = "USER")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    UserApp toEntity(CreateUserAppRequest request);
}
