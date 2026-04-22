package com.nttdata.cocheshexagonal.adapters.in.web.controller;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.request.CreateCarRequest;
import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.CarResponse;
import com.nttdata.cocheshexagonal.adapters.in.web.mapper.CarApiMapper;
import com.nttdata.cocheshexagonal.domain.model.Car;
import com.nttdata.cocheshexagonal.domain.port.in.car.CreateCar;
import com.nttdata.cocheshexagonal.domain.port.in.car.DeleteCar;
import com.nttdata.cocheshexagonal.domain.port.in.car.GetCarById;
import com.nttdata.cocheshexagonal.domain.port.in.car.GetCars;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CreateCar createCarUseCase;
    private final DeleteCar deleteCarUseCase;
    private final GetCarById getCarByIdUseCase;
    private final GetCars getCarsUseCase;
    private final CarApiMapper mapper;

    public CarController(CreateCar createCarUseCase,GetCars getCarsUseCase, DeleteCar deleteCarUseCase, GetCarById getCarByIdUseCase , CarApiMapper mapper) {
        this.createCarUseCase = createCarUseCase;
        this.deleteCarUseCase = deleteCarUseCase;
        this.getCarByIdUseCase = getCarByIdUseCase;
        this.getCarsUseCase = getCarsUseCase;
        this.mapper = mapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarResponse> getCarById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponse(getCarByIdUseCase.execute(id)));
    }

    @GetMapping
    public ResponseEntity<List<CarResponse>> getCars() {
        return ResponseEntity.ok(
                getCarsUseCase.execute().stream()
                .map(mapper::toResponse)
                .toList());
    }

    @PostMapping
    public ResponseEntity<CarResponse> createCar(@RequestBody CreateCarRequest request) {
        Car car = mapper.toDomain(request);
        return ResponseEntity.status(201).body(mapper.toResponse(createCarUseCase.execute(car)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        deleteCarUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
