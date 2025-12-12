package com.imd.common.events;
import java.io.Serializable;
import java.util.UUID;

public record SalaryValidated(UUID eventId, String name, String position, Double salary) implements Serializable, EmployeeEvent {}