package com.nttdata.cocheshexagonal.application.usecase.user;

import com.nttdata.cocheshexagonal.domain.model.User;
import com.nttdata.cocheshexagonal.domain.port.in.user.DeleteUser;
import com.nttdata.cocheshexagonal.domain.port.out.UserRepository;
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
