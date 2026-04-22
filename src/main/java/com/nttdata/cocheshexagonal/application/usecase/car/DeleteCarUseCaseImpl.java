package com.nttdata.cocheshexagonal.application.usecase.car;

import com.nttdata.cocheshexagonal.domain.port.in.car.DeleteCar;
import com.nttdata.cocheshexagonal.domain.port.out.CarRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteCarUseCaseImpl implements DeleteCar {

    private final CarRepository carRepository;

    public DeleteCarUseCaseImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public void execute(Long id) {
        carRepository.deleteById(id);
    }
}
