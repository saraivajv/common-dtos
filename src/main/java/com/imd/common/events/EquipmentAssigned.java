package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EquipmentAssigned(
        UUID eventId,
        String name,
        Double salary
) implements Serializable, EmployeeEvent {}