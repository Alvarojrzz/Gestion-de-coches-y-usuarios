package com.cocheshexagonal.application.usecase.user;

import com.cocheshexagonal.domain.model.User;
import com.cocheshexagonal.domain.port.in.user.GetUsers;
import com.cocheshexagonal.domain.port.out.UserRepository;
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
