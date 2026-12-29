package com.sharmaji.dto;

import java.time.LocalDateTime;

public record EmployeeResponse(
    Long id,
    String name,
    String department,
    Double salary,
    LocalDateTime createdAt
    ) {
}
