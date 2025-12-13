package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.io.Serializable;
import java.util.UUID;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type",
        defaultImpl = EmployeeCreationRequested.class
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = EmployeeCreationRequested.class, name = "EmployeeCreationRequested"),
        @JsonSubTypes.Type(value = SalaryValidated.class, name = "SalaryValidated"),
        @JsonSubTypes.Type(value = SalaryRejected.class, name = "SalaryRejected"),
        @JsonSubTypes.Type(value = EmployeeApproved.class, name = "EmployeeApproved"),

        @JsonSubTypes.Type(value = EquipmentAssigned.class, name = "EquipmentAssigned"),
        @JsonSubTypes.Type(value = EquipmentUnavailable.class, name = "EquipmentUnavailable"),
        @JsonSubTypes.Type(value = EmployeePersistenceFailed.class, name = "EmployeePersistenceFailed")
})
public sealed interface EmployeeEvent extends Serializable
        permits EmployeeCreationRequested,
        SalaryValidated,
        SalaryRejected,
        EmployeeApproved,
        EquipmentAssigned,
        EquipmentUnavailable,
        EmployeePersistenceFailed
{
    UUID eventId();
}