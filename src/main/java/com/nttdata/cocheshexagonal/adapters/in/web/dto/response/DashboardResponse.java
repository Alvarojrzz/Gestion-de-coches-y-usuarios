package com.nttdata.cocheshexagonal.adapters.in.web.dto.response;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.stats.*;

public record DashboardResponse(
        CarStats cars,
        UserStats users
) {}