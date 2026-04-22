package com.cocheshexagonal.application.usecase.dashboard;

import com.cocheshexagonal.adapters.in.web.dto.response.CarResponse;
import com.cocheshexagonal.adapters.in.web.dto.response.DashboardResponse;
import com.cocheshexagonal.adapters.in.web.dto.response.UserResponse;
import com.cocheshexagonal.adapters.in.web.dto.stats.CarStats;
import com.cocheshexagonal.adapters.in.web.dto.stats.UserStats;
import com.cocheshexagonal.adapters.in.web.mapper.CarApiMapper;
import com.cocheshexagonal.adapters.in.web.mapper.UserApiMapper;
import com.cocheshexagonal.domain.model.Car;
import com.cocheshexagonal.domain.model.User;
import com.cocheshexagonal.domain.port.in.dashboard.GetDashboardData;
import com.cocheshexagonal.domain.port.out.CarRepository;
import com.cocheshexagonal.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardUseCaseImpl implements GetDashboardData {

    private final CarRepository carRepository;
    private final UserRepository userRepository;

    private final UserApiMapper userMapper;
    private final CarApiMapper carMapper;

    public  DashboardUseCaseImpl(CarRepository carRepository, UserRepository userRepository, UserApiMapper userMapper, CarApiMapper carMapper) {
        this.carRepository = carRepository;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.carMapper = carMapper;
    }

    @Override
    public DashboardResponse execute() {

        List<Car> cars = carRepository.findAll();
        List<User> users = userRepository.findAll();

        List<CarResponse> totalCars = cars.stream()
                .map(carMapper::toResponse)
                .toList();

        List<UserResponse> totalUsers = users.stream()
                .map(userMapper::toResponse)
                .toList();

        return new DashboardResponse(
                new CarStats(totalCars),
                new UserStats(totalUsers)
        );
    }
}
