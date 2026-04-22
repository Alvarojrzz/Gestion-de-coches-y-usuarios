package com.cocheshexagonal.domain.port.in.car;

import com.cocheshexagonal.domain.model.Car;

import java.util.List;

public interface GetCars {

    List<Car> execute();
}
