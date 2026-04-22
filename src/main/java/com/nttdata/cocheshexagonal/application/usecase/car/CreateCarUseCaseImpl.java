package com.nttdata.cocheshexagonal.application.usecase.car;

import com.nttdata.cocheshexagonal.domain.model.Car;
import com.nttdata.cocheshexagonal.domain.port.in.car.CreateCar;
import com.nttdata.cocheshexagonal.domain.port.out.CarRepository;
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