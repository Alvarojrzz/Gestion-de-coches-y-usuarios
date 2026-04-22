package com.nttdata.cocheshexagonal.domain.port.in.car;

import com.nttdata.cocheshexagonal.domain.model.Car;

import java.util.List;

public interface GetCars {

    List<Car> execute();
}
