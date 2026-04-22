package com.nttdata.cocheshexagonal.application.usecase.car;

import com.nttdata.cocheshexagonal.domain.model.Car;
import com.nttdata.cocheshexagonal.domain.port.in.car.GetCars;
import com.nttdata.cocheshexagonal.domain.port.out.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetCarsUseCaseImpl implements GetCars {

    private final CarRepository repository;

    public GetCarsUseCaseImpl(CarRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Car> execute() {
        return repository.findAll();
    }
}
