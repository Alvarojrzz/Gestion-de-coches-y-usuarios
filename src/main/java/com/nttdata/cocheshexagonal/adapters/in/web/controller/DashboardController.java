package com.nttdata.cocheshexagonal.adapters.in.web.controller;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.DashboardResponse;
import com.nttdata.cocheshexagonal.domain.port.in.dashboard.GetDashboardData;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final GetDashboardData dashboardUseCase;

    public DashboardController(GetDashboardData dashboardUseCase) {
        this.dashboardUseCase = dashboardUseCase;
    }

    @GetMapping
    public ResponseEntity<DashboardResponse> getData() {
        return ResponseEntity.ok(dashboardUseCase.execute());
    }
}
