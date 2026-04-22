package com.nttdata.cocheshexagonal.adapters.out.persistence.repository;

import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.CarEntity;
import com.nttdata.cocheshexagonal.adapters.out.persistence.mapper.CarMapper;
import com.nttdata.cocheshexagonal.domain.model.Car;
import com.nttdata.cocheshexagonal.domain.port.out.CarRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class CarRepositoryImpl implements CarRepository {

    private final SpringDataCarRepository springDataCarRepository;
    private final CarMapper carMapper;

    public CarRepositoryImpl(SpringDataCarRepository springDataCarRepository,
                             CarMapper carMapper) {
        this.springDataCarRepository = springDataCarRepository;
        this.carMapper = carMapper;
    }

    @Override
    public Car save(Car car) {
        CarEntity entity = carMapper.toEntity(car);
        CarEntity saved = springDataCarRepository.save(entity);
        return carMapper.toDomain(saved);
    }

    @Override
    public Car findById(Long id) {
        return springDataCarRepository.findById(id)
                .map(carMapper::toDomain)
                .orElse(null);
    }

    @Override
    public List<Car> findAll() {
        return springDataCarRepository.findAll()
                .stream()
                .map(carMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        springDataCarRepository.deleteById(id);
    }

    @Override
    public void update(Car car) {
        CarEntity entity = carMapper.toEntity(car);
        springDataCarRepository.save(entity);
    }
}