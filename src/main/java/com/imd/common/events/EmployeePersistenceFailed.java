package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EmployeePersistenceFailed(
        UUID eventId,
        String reason
) implements Serializable, EmployeeEvent {}