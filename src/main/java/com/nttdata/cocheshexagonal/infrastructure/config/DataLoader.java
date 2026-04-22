package com.nttdata.cocheshexagonal.infrastructure.config;

import com.nttdata.cocheshexagonal.domain.model.Car;
import com.nttdata.cocheshexagonal.domain.model.User;
import com.nttdata.cocheshexagonal.domain.port.in.car.CreateCar;
import com.nttdata.cocheshexagonal.domain.port.in.user.CreateUser;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CreateCar createCarUseCase;
    private final CreateUser createUserUseCase;

    public DataLoader(CreateCar createCarUseCase ,  CreateUser createUserUseCase) {
        this.createCarUseCase = createCarUseCase;
        this.createUserUseCase = createUserUseCase;
    }

    @Override
    public void run(String... args) {
        createCarUseCase.execute(new Car(null, "BMW", "M3", "Red"));
        createCarUseCase.execute(new Car(null, "Audi", "A4", "Black"));
        createUserUseCase.execute(new User(null, "John Doe"));
        createUserUseCase.execute(new User(null, "Jane Doe"));
        createUserUseCase.execute(new User(null, "Mike Doe"));
    }
}