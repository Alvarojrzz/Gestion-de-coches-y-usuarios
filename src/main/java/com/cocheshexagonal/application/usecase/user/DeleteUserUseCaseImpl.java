package com.cocheshexagonal.application.usecase.user;

import com.cocheshexagonal.domain.port.in.user.DeleteUser;
import com.cocheshexagonal.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteUserUseCaseImpl implements DeleteUser {

    private final UserRepository repository;

    public DeleteUserUseCaseImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public void execute(Long id) {
        repository.deleteUser(id);
    }
}
