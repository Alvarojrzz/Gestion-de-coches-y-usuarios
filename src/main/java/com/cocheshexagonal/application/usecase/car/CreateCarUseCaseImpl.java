package com.cocheshexagonal.application.usecase.car;

import com.cocheshexagonal.domain.model.Car;
import com.cocheshexagonal.domain.port.in.car.CreateCar;
import com.cocheshexagonal.domain.port.out.CarRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateCarUseCaseImpl implements CreateCar {

    private final CarRepository carRepository;

    public CreateCarUseCaseImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car execute(Car car) {
        return carRepository.save(car);
    }
}