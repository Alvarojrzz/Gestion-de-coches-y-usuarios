package com.nttdata.cocheshexagonal.adapters.in.web.controller;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.request.CreateUserRequest;
import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.UserResponse;
import com.nttdata.cocheshexagonal.adapters.in.web.mapper.UserApiMapper;
import com.nttdata.cocheshexagonal.domain.model.User;
import com.nttdata.cocheshexagonal.domain.port.in.user.CreateUser;
import com.nttdata.cocheshexagonal.domain.port.in.user.DeleteUser;
import com.nttdata.cocheshexagonal.domain.port.in.user.GetUsers;
import com.nttdata.cocheshexagonal.domain.port.in.user.GetUserById;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserApiMapper mapper;
    private final CreateUser createUserUseCase;
    private final DeleteUser deleteUserUseCase;
    private final GetUserById getUserByIdUseCase;
    private final GetUsers getUsersUseCase;

    public UserController(UserApiMapper mapper , CreateUser createUserUseCase , DeleteUser deleteUserUseCase, GetUserById getUserByIdUseCase, GetUsers getUsersUseCase) {
        this.mapper = mapper;
        this.createUserUseCase = createUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.getUserByIdUseCase = getUserByIdUseCase;
        this.getUsersUseCase = getUsersUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
        User user = getUserByIdUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponse(user));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers()
    {
        return ResponseEntity.ok(
                getUsersUseCase.execute()
                        .stream()
                        .map(mapper::toResponse)
                        .toList()
        );
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        User user = createUserUseCase.execute(mapper.toDomain(request));
        return ResponseEntity.status(201).body(mapper.toResponse(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        deleteUserUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
