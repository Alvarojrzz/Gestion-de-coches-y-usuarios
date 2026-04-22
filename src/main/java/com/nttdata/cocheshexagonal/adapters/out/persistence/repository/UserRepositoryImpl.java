package com.nttdata.cocheshexagonal.adapters.out.persistence.repository;

import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.UserEntity;
import com.nttdata.cocheshexagonal.adapters.out.persistence.mapper.UserMapper;
import com.nttdata.cocheshexagonal.domain.model.User;
import com.nttdata.cocheshexagonal.domain.port.out.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final SpringDataUserRepository repository;
    private final UserMapper mapper;

    public UserRepositoryImpl(SpringDataUserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public User createUser(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity created = repository.save(entity);
        return mapper.toDomain(created);
    }

    @Override
    public User getUserByName(String name) {
        UserEntity entity = repository.findByName(name);
        return mapper.toDomain(entity);
    }

    @Override
    public User getUserById(Long id) {
        Optional<UserEntity> entity = repository.findById(id);
        assert entity.orElse(null) != null;
        return mapper.toDomain(entity.orElse(null));
    }

    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        repository.delete(mapper.toEntity(user));
    }

    @Override
    public List<User> findAll()
    {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }
}
