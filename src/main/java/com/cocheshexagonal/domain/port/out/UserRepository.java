package com.cocheshexagonal.domain.port.out;

import com.cocheshexagonal.domain.model.User;

import java.util.List;

public interface UserRepository {
    User createUser(User user);
    User getUserByName(String name);

    User getUserById(Long id);

    void deleteUser(Long id);

    List<User> findAll();
}
