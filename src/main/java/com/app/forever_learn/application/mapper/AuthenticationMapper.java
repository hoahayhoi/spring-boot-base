package com.app.forever_learn.application.mapper;

import com.app.forever_learn.domain.dto.authentication.UserDTO;
import com.app.forever_learn.domain.model.auth.Role;
import com.app.forever_learn.domain.model.auth.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AuthenticationMapper {
    UserDTO toUserDTO(User user);

    default List<String> toRoles(List<Role> roles) {
        return roles.stream().map(role -> role.getName().name()).toList();
    }
}
