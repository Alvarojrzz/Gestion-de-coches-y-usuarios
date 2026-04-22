package com.nttdata.cocheshexagonal.domain.port.in.car;

import com.nttdata.cocheshexagonal.domain.model.Car;

public interface CreateCar {
    Car execute(Car car);
}
