package com.nttdata.cocheshexagonal.adapters.out.persistence.mapper;

import com.nttdata.cocheshexagonal.adapters.out.persistence.entity.CarEntity;
import com.nttdata.cocheshexagonal.domain.model.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    public Car toDomain (CarEntity entity)
    {
        return new Car(
                entity.getId(),
                entity.getName(),
                entity.getModel(),
                entity.getColor()
        );
    }

    public CarEntity toEntity(Car car)
    {
        CarEntity carEntity = new CarEntity();
        carEntity.setId(car.getId());
        carEntity.setColor(car.getColor());
        carEntity.setModel(car.getModel());
        carEntity.setName(car.getName());

        return carEntity;
    }
}
