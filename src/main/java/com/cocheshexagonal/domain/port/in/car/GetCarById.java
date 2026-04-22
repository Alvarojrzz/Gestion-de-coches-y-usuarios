package com.cocheshexagonal.domain.port.in.car;

import com.cocheshexagonal.domain.model.Car;

public interface GetCarById {
    Car execute(Long id);
}
