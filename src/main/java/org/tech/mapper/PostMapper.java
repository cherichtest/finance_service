package org.tech.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tech.dto.request.CreatePostRequest;
import org.tech.dto.response.PostResponse;
import org.tech.entity.Post;

@Mapper(componentModel = "spring")
public interface PostMapper {
    PostResponse toResponse(Post post);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    Post toEntity(CreatePostRequest request);
}
