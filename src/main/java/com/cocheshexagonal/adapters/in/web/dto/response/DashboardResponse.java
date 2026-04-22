package com.cocheshexagonal.adapters.in.web.dto.response;

import com.cocheshexagonal.adapters.in.web.dto.stats.CarStats;
import com.cocheshexagonal.adapters.in.web.dto.stats.UserStats;

public record DashboardResponse(
        CarStats cars,
        UserStats users
) {}