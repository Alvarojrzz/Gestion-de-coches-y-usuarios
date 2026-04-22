package com.nttdata.cocheshexagonal.application.usecase.user;

import com.nttdata.cocheshexagonal.domain.model.User;
import com.nttdata.cocheshexagonal.domain.port.in.user.CreateUser;
import com.nttdata.cocheshexagonal.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateUserUseCaseImpl implements CreateUser {

    private final UserRepository repository;

    public CreateUserUseCaseImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User execute(User user) {
        return repository.createUser(user);
    }
}
