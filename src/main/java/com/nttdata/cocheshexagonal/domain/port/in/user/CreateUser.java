package com.nttdata.cocheshexagonal.domain.port.in.user;

import com.nttdata.cocheshexagonal.domain.model.User;

public interface CreateUser {
    User execute(User user);
}
