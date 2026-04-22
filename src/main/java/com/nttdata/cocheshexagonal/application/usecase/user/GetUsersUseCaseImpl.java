package com.nttdata.cocheshexagonal.application.usecase.user;

import com.nttdata.cocheshexagonal.domain.model.User;
import com.nttdata.cocheshexagonal.domain.port.in.user.GetUsers;
import com.nttdata.cocheshexagonal.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetUsersUseCaseImpl implements GetUsers {
    private final UserRepository userRepository;
    public GetUsersUseCaseImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public List<User> execute() {
        return userRepository.findAll();
    }
}
