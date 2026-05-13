package com.omkesh.user.mapper;

import com.omkesh.user.dto.UserDTO;
import com.omkesh.user.entity.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring") // "spring" allows you to @Autowired the mapper
public interface UserMapper {

    // If field names match exactly, no @Mapping is needed
    UserDTO toDto(Users user);

    // If field names differ, use @Mapping
    // @Mapping(source = "username", target = "name")
    Users toEntity(UserDTO userDTO);
}