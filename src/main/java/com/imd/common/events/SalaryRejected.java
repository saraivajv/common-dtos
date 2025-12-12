package com.imd.common.events;
import java.io.Serializable;
import java.util.UUID;

public record SalaryRejected(UUID eventId, String reason) implements Serializable, EmployeeEvent {}