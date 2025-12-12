package com.imd.common.events;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EmployeeCreationRequested(UUID eventId, String name, String position, Double salary) implements Serializable, EmployeeEvent {}