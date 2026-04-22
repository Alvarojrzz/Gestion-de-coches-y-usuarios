package com.cocheshexagonal.application.usecase.car;

import com.cocheshexagonal.domain.model.Car;
import com.cocheshexagonal.domain.port.in.car.GetCarById;
import com.cocheshexagonal.domain.port.out.CarRepository;
import org.springframework.stereotype.Service;

@Service
public class GetCarByIdUseCaseImpl implements GetCarById {
    private final CarRepository carRepository;

    public GetCarByIdUseCaseImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car execute(Long id) {
        return carRepository.findById(id);
    }
}
