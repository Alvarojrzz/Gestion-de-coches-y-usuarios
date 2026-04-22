package com.nttdata.cocheshexagonal.adapters.in.web.mapper;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.request.CreateUserRequest;
import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.UserResponse;
import com.nttdata.cocheshexagonal.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserApiMapper {

    public User toDomain(CreateUserRequest request) {
        return new User(
                null,
                request.name()
        );
    }

    public UserResponse toResponse(User dto) {
        return new UserResponse(
                dto.getId(),
                dto.getName()
        );
    }
}
