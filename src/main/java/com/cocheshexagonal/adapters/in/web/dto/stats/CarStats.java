package com.cocheshexagonal.adapters.in.web.dto.stats;

import com.cocheshexagonal.adapters.in.web.dto.response.CarResponse;

import java.util.List;

public record CarStats(
        List<CarResponse> total
) {}