package com.nttdata.cocheshexagonal.adapters.out.persistence.repository;

import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByName(String name);
}
