package com.nttdata.cocheshexagonal.domain.port.in.user;

import com.nttdata.cocheshexagonal.domain.model.User;

import java.util.List;

public interface GetUsers {
    List<User> execute();
}
