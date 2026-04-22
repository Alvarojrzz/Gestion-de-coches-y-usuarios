package com.nttdata.cocheshexagonal.domain.port.out;

import com.nttdata.cocheshexagonal.domain.model.Car;

import java.util.List;

public interface CarRepository {

    Car save(Car car);
    Car findById(Long id);
    List<Car> findAll();

    void deleteById(Long id);
    void update(Car car);
}
