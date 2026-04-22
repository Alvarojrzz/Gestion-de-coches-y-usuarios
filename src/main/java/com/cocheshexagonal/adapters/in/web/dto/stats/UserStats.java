package com.cocheshexagonal.adapters.in.web.dto.stats;

import com.cocheshexagonal.adapters.in.web.dto.response.UserResponse;

import java.util.List;

public record UserStats(
        List<UserResponse> total
) {}