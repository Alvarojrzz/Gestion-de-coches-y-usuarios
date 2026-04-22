package com.nttdata.cocheshexagonal.adapters.in.web.mapper;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.request.CreateCarRequest;
import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.CarResponse;
import com.nttdata.cocheshexagonal.domain.model.Car;
import org.springframework.stereotype.Component;

@Component
public class CarApiMapper {

    public Car toDomain(CreateCarRequest request) {
        return new Car(
                null,
                request.name(),
                request.model(),
                request.color()
        );
    }

    public CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getId() ,
                car.getName() ,
                car.getModel() ,
                car.getColor()
        );
    }
}