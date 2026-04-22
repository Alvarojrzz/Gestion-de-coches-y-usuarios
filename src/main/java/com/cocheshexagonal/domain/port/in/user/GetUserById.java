package com.cocheshexagonal.domain.port.in.user;

import com.cocheshexagonal.domain.model.User;

public interface GetUserById {
    User execute(Long id);
}
