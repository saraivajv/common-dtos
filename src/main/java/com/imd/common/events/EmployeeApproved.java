package com.imd.common.events;
import java.io.Serializable;
import java.util.UUID;

public record EmployeeApproved(UUID eventId, UUID dbId) implements Serializable, EmployeeEvent {}