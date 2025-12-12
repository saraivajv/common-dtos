package com.imd.common.events;

public record EmployeeResult(
        String employeeId,
        boolean approved,
        String message
) {}