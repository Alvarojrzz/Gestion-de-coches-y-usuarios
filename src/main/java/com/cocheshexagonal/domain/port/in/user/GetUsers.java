package com.cocheshexagonal.domain.port.in.user;

import com.cocheshexagonal.domain.model.User;

import java.util.List;

public interface GetUsers {
    List<User> execute();
}
