package com.cocheshexagonal.application.usecase.user;

import com.cocheshexagonal.domain.model.User;
import com.cocheshexagonal.domain.port.in.user.GetUserById;
import com.cocheshexagonal.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class GetUserByIdUseCaseImpl implements GetUserById {

    private final UserRepository repository;

    public GetUserByIdUseCaseImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User execute(Long id) {
        return repository.getUserById(id);
    }
}
