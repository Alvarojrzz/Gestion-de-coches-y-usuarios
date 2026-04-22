package com.nttdata.cocheshexagonal.domain.port.in.dashboard;

import com.nttdata.cocheshexagonal.adapters.in.web.dto.response.DashboardResponse;

public interface GetDashboardData {
    DashboardResponse execute();
}
