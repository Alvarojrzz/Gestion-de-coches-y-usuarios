package com.nttdata.cocheshexagonal.adapters.out.persistence.repository;

import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SpringDataCarRepository extends JpaRepository<CarEntity,Long> {
}
