package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.io.Serializable;
import java.util.UUID;

// 1. Diz ao Jackson para procurar uma propriedade chamada "type" (ou "clazz", ou o que preferir)
//    PROPERTY significa que vai ser um campo dentro do JSON
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
// 2. Mapeia os valores desse campo para as Classes Concretas
@JsonSubTypes({
        @JsonSubTypes.Type(value = EmployeeCreationRequested.class, name = "EmployeeCreationRequested"),
        @JsonSubTypes.Type(value = SalaryValidated.class, name = "SalaryValidated"),
        @JsonSubTypes.Type(value = SalaryRejected.class, name = "SalaryRejected"),
        @JsonSubTypes.Type(value = EmployeeApproved.class, name = "EmployeeApproved")
})
public sealed interface EmployeeEvent extends Serializable
        permits EmployeeCreationRequested, SalaryValidated, SalaryRejected, EmployeeApproved {

    UUID eventId();
}