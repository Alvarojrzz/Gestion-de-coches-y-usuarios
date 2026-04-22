package com.nttdata.cocheshexagonal.adapters.out.persistence.mapper;

import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.CarEntity;
import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.UserEntity;
import com.nttdata.cocheshexagonal.domain.model.Car;
import com.nttdata.cocheshexagonal.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain (UserEntity entity)
    {
        return new User(
                entity.getId(),
                entity.getName()
        );
    }

    public UserEntity toEntity(User user)
    {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(user.getId());
        userEntity.setName(user.getName());

        return userEntity;
    }
}
