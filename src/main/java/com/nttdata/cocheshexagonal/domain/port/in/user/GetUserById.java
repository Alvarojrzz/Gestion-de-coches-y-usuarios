package com.nttdata.cocheshexagonal.domain.port.in.user;

import com.nttdata.cocheshexagonal.domain.model.User;

public interface GetUserById {
    User execute(Long id);
}
