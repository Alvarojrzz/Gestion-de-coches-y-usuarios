package com.nttdata.cocheshexagonal.adapters.in.web.dto.stats;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.CarResponse;

import java.util.List;

public record CarStats(
        List<CarResponse> total
) {}